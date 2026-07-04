package edu.bfu.javacourse.hw00basics;

import java.io.PrintWriter;

public final class Hw00BasicsMain {
    private Hw00BasicsMain() {
    }

    public static void main(String[] args) {
        int exitCode = Hw00BasicsCli.execute(
                args,
                new PrintWriter(System.out, true),
                new PrintWriter(System.err, true)
        );
        System.exit(exitCode);
    }
}
