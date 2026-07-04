package edu.bfu.javacourse.hw02methods;

import java.io.PrintWriter;

public final class Hw02MethodsMain {
    private Hw02MethodsMain() {
    }

    public static void main(String[] args) {
        int exitCode = Hw02MethodsCli.execute(
                args,
                new PrintWriter(System.out, true),
                new PrintWriter(System.err, true)
        );
        System.exit(exitCode);
    }
}
