package edu.bfu.javacourse.hw03classes;

import java.io.PrintWriter;

public final class Hw03ClassesMain {
    private Hw03ClassesMain() {
    }

    public static void main(String[] args) {
        System.exit(Hw03ClassesCli.execute(
                args,
                new PrintWriter(System.out, true),
                new PrintWriter(System.err, true)
        ));
    }
}
