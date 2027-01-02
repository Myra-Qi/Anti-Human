package antihuman;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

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
        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);
        while (true) {
            System.out.print("ah> ");

            String line = reader.readLine();

            if (line == null)
                break;

            Scanner scanner = new Scanner(line);
            List<Token> tokens = scanner.scanTokens();

            for (Token token : tokens) {
                System.out.println(token);
            }
        }
    }
}
