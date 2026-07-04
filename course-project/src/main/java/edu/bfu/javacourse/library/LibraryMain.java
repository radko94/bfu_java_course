package edu.bfu.javacourse.library;

import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public final class LibraryMain {

    private LibraryMain() {
    }

    public static void main(String[] args) {
        LibraryApplication application = new LibraryApplication();
        int exitCode = application.run(
            args,
            new InputStreamReader(System.in, StandardCharsets.UTF_8),
            new PrintWriter(new OutputStreamWriter(System.out, StandardCharsets.UTF_8), true),
            new PrintWriter(new OutputStreamWriter(System.err, StandardCharsets.UTF_8), true)
        );
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }
}
