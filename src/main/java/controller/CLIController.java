package controller;

import view.CLIView;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

public class CLIController {
    public static final CLIController instance = new CLIController();

    private CLIController() {}

    public static CLIController getInstance() {
        return instance;
    }

    public void runConsoleLoop() {
        CLIView.showHelp();

        Scanner scanner = new Scanner(System.in);

        while(true) {
            String[] tokens = scanner.nextLine().trim().toUpperCase().split("\\s+");
            String command = tokens[0];
            String[] args = Arrays.copyOfRange(tokens, 1, tokens.length);

            if (!CLICommand.isCommandValid(command)) {
                CLIView.showUnknownCommand(command);
                CLIView.showHelp();
            } else {
                try {
                    CLICommand.valueOf(command).executeCommand(args);
                } catch (Exception e) {
                    CLIView.showError(e.getMessage());
                }

            }
        }
    }

    public static String getHelp() {
        return Arrays.stream(CLICommand.values()).map(CLICommand::getTooltip).toList().toString();
    }

    public void printFeaturesStateAsLog(List<String> featuresStateLog) {
        featuresStateLog.forEach(System.out::println);
    }

    // in this enum we can add a new command very easily, just define the function that it does and override the tooltip if necessary
    private enum CLICommand {
        HELP(
                _ -> CLIView.showHelp(),
                "help"
        ),
        ACTIVATE(
                args -> {
                    checkArgsNotEmpty(args);
                    AppController.getInstance().activate(new String[]{}, args);
                    },
                "activate [feature1 feature2 ... featureN]"
        ),
        DEACTIVATE(
                args -> {
                    checkArgsNotEmpty(args);
                    AppController.getInstance().activate(args, new String[]{});
                    },
                "deactivate [feature1 feature 2 ... featureN]"
        ),
        LOGSTATE(
                _ -> Arrays.stream(AppController.getInstance().getStateAsLog()).forEach(System.out::println),
                "logState"
        ),
        LOGHISTORY(
                _ -> AppController.getInstance().getLogHistory().forEach(System.out::println),
                "logHistory"
        ),
        ENABLEUI(
                _-> AppController.getInstance().enableUIView(),
                "enableUI"
        ),
        DISABLEUI(
                _ -> AppController.getInstance().disableUIView(),
                "disableUI"
        ),
        EXIT(
                _ -> System.exit(0),
                "exit"
        );

        private final Consumer<String[]> action;
        // the tooltip is what is shown for each command (if none is provided, only the name is the tooltip)
        private final String tooltip;

        CLICommand(Consumer<String[]> action, String tooltip) {
            this.action = action;
            this.tooltip = tooltip;
        }

        public void executeCommand(String[] args) {
            this.action.accept(args);
        }

        public String getTooltip() {
            return tooltip;
        }

        public static boolean isCommandValid(String command) {
            try {
                CLICommand.valueOf(command);
            } catch (Exception e) {
                return false;
            }
            return true;
        }

        private static void checkArgsNotEmpty(String[] args) throws IllegalArgumentException {
            if (args.length == 0) {
                throw new IllegalArgumentException("Command arguments cannot be empty");
            }
        }
    }
}
