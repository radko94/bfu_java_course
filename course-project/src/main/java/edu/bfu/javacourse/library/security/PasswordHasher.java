package edu.bfu.javacourse.library.security;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Objects;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class PasswordHasher {

    public static final int DEFAULT_ITERATIONS = 600_000;

    private static final String STORAGE_NAME = "pbkdf2-sha256";
    private static final String JCA_NAME = "PBKDF2WithHmacSHA256";
    private static final int SALT_BYTES = 16;
    private static final int HASH_BITS = 256;
    private static final int MAX_STORED_ITERATIONS = 10_000_000;

    private final int iterations;
    private final SecureRandom secureRandom;

    public PasswordHasher() {
        this(DEFAULT_ITERATIONS, new SecureRandom());
    }

    public PasswordHasher(int iterations, SecureRandom secureRandom) {
        if (iterations < 1 || iterations > MAX_STORED_ITERATIONS) {
            throw new IllegalArgumentException("iterations must be between 1 and " + MAX_STORED_ITERATIONS);
        }
        this.iterations = iterations;
        this.secureRandom = Objects.requireNonNull(secureRandom, "secureRandom");
    }

    public String hash(char[] password) {
        Objects.requireNonNull(password, "password");
        byte[] salt = new byte[SALT_BYTES];
        secureRandom.nextBytes(salt);
        byte[] hash = derive(password, salt, iterations);
        Base64.Encoder encoder = Base64.getUrlEncoder().withoutPadding();
        return STORAGE_NAME
            + "$" + iterations
            + "$" + encoder.encodeToString(salt)
            + "$" + encoder.encodeToString(hash);
    }

    public boolean matches(char[] password, String encodedHash) {
        Objects.requireNonNull(password, "password");
        if (encodedHash == null) {
            return false;
        }

        try {
            String[] parts = encodedHash.split("\\$", -1);
            if (parts.length != 4 || !STORAGE_NAME.equals(parts[0])) {
                return false;
            }

            int storedIterations = Integer.parseInt(parts[1]);
            if (storedIterations < 1 || storedIterations > MAX_STORED_ITERATIONS) {
                return false;
            }

            Base64.Decoder decoder = Base64.getUrlDecoder();
            byte[] salt = decoder.decode(parts[2]);
            byte[] expected = decoder.decode(parts[3]);
            if (salt.length < SALT_BYTES || expected.length != HASH_BITS / Byte.SIZE) {
                return false;
            }

            byte[] actual = derive(password, salt, storedIterations);
            return MessageDigest.isEqual(expected, actual);
        } catch (IllegalArgumentException exception) {
            return false;
        }
    }

    private static byte[] derive(char[] password, byte[] salt, int iterations) {
        PBEKeySpec keySpec = new PBEKeySpec(password, salt, iterations, HASH_BITS);
        try {
            return SecretKeyFactory.getInstance(JCA_NAME).generateSecret(keySpec).getEncoded();
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("PBKDF2-HMAC-SHA-256 is unavailable.", exception);
        } finally {
            keySpec.clearPassword();
        }
    }
}
