package edu.bfu.javacourse.hw07multilevelinheritance;

import java.io.PrintWriter;

public final class Hw07MultilevelInheritanceMain {
    private Hw07MultilevelInheritanceMain() {
    }

    public static void main(String[] args) {
        int exitCode = Hw07MultilevelInheritanceCli.execute(
                args,
                new PrintWriter(System.out, true),
                new PrintWriter(System.err, true)
        );
        System.exit(exitCode);
    }
}
