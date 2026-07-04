package edu.bfu.javacourse.hw01arrays;

import java.io.PrintWriter;

public final class Hw01ArraysMain {
    private Hw01ArraysMain() {
    }

    public static void main(String[] args) {
        System.exit(Hw01ArraysCli.execute(
                args,
                new PrintWriter(System.out, true),
                new PrintWriter(System.err, true)
        ));
    }
}
