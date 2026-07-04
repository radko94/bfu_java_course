package edu.bfu.javacourse.hw08fileio;

import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public final class Hw08FileIoMain {

    private Hw08FileIoMain() {
    }

    public static void main(String[] args) {
        Hw08FileIoCli cli = new Hw08FileIoCli();
        int exitCode = cli.execute(
            args,
            new OutputStreamWriter(System.out, StandardCharsets.UTF_8),
            new OutputStreamWriter(System.err, StandardCharsets.UTF_8)
        );
        System.exit(exitCode);
    }
}
