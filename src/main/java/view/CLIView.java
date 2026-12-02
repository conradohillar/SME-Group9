package view;

import controller.CLIController;

import java.io.PrintStream;
import java.util.List;

public class CLIView {

    private static final PrintStream output = System.out;

    public static void showHelp() {
        output.println("Available commands: " + CLIController.getHelp());
        output.println("Ps: to see the full list of features for activation/deactivation run the \"log\" command");
    }

    public static void showUnknownCommand(String command) {
        output.println("Unknown command \"" + command + "\"");
    }

    public static void showError(String errorMessage) {
        output.println("Error: " + errorMessage);
    }

    public static void showLogHistory(List<String> logHistory) {
        if (logHistory.isEmpty()) {
            output.println("No log history available.");
            return;
        }
        for (String log : logHistory) {
            output.println(log);
        }

    }
}
