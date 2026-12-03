package antihuman;

import java.io.IOException;

public class AntiHuman {

    public static void main(String[] args) throws IOException {
        if (args.length > 1) {
            System.out.println("Usage: ah [script]");
            System.exit(64);
        } else if (args.length == 1) {
            runFile(args[0]);
        } else {
            runPrompt();
        }
    }

    private static void runFile(String path) throws IOException {
        // TODO: Read and execute a source file.
    }

    private static void runPrompt() throws IOException {
        // TODO: Start the interactive prompt.
    }
}
