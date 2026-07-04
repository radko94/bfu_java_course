package edu.bfu.javacourse.hw05arraylist;

import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public final class Hw05ArrayListMain {

    private Hw05ArrayListMain() {
    }

    public static void main(String[] args) {
        Hw05ArrayListCli cli = new Hw05ArrayListCli();
        int exitCode = cli.execute(
            args,
            new OutputStreamWriter(System.out, StandardCharsets.UTF_8),
            new OutputStreamWriter(System.err, StandardCharsets.UTF_8)
        );
        System.exit(exitCode);
    }
}
