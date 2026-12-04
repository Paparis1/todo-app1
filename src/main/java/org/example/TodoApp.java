package org.example;

import java.util.List;
import java.util.Scanner;

public class TodoApp {

    private static final String HELP_TEXT =
            "Simple Todo CLI. Commands: add <task>, remove <index>, done <index>, search <text>, list, clear, exit";

    private static final String UNKNOWN_COMMAND_TEXT =
            "Unknown command. Commands: add, remove, done, search, list, clear, exit";

    public static void main(String[] args) {
        TodoList list = new TodoList();
        Scanner scanner = new Scanner(System.in);
        System.out.println(HELP_TEXT);

        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split(" ", 2);
            String command = parts[0].toLowerCase();
            String argument = parts.length > 1 ? parts[1].trim() : "";

            switch (command) {
                case "add":
                    if (argument.isEmpty()) {
                        System.out.println("Usage: add <task>");
                    } else {
                        list.add(argument);
                        System.out.println("Added.");
                    }
                    break;

                case "remove":
                    if (argument.isEmpty()) {
                        System.out.println("Usage: remove <index>");
                        break;
                    }
                    Integer removeIndex = parseIndex(argument);
                    if (removeIndex == null) {
                        System.out.println("Invalid index.");
                    } else if (list.remove(removeIndex)) {
                        System.out.println("Removed.");
                    } else {
                        System.out.println("Index out of range.");
                    }
                    break;

                case "done":
                    if (argument.isEmpty()) {
                        System.out.println("Usage: done <index>");
                        break;
                    }
                    Integer doneIndex = parseIndex(argument);
                    if (doneIndex == null) {
                        System.out.println("Invalid index.");
                    } else if (list.markDone(doneIndex)) {
                        System.out.println("Marked as done.");
                    } else {
                        System.out.println("Index out of range.");
                    }
                    break;

                case "search":
                    if (argument.isEmpty()) {
                        System.out.println("Usage: search <text>");
                        break;
                    }
                    List<Integer> matches = list.search(argument);
                    if (matches.isEmpty()) {
                        System.out.println("No matches.");
                    } else {
                        List<String> foundTitles = list.getAll();
                        for (int index : matches) {
                            printTask(index, foundTitles.get(index), list.isDone(index));
                        }
                    }
                    break;

                case "list":
                    List<String> allTasks = list.getAll();
                    if (allTasks.isEmpty()) {
                        System.out.println("(empty)");
                    } else {
                        for (int i = 0; i < allTasks.size(); i++) {
                            printTask(i, allTasks.get(i), list.isDone(i));
                        }
                    }
                    break;

                case "clear":
                    int removedCount = list.size();
                    list.clear();
                    System.out.println("Cleared " + removedCount + " task(s).");
                    break;

                case "exit":
                    System.out.println("Bye!");
                    scanner.close();
                    return;

                default:
                    System.out.println(UNKNOWN_COMMAND_TEXT);
            }
        }
    }

    private static void printTask(int index, String title, boolean done) {
        System.out.printf("%d: [%s] %s%n", index, done ? "x" : " ", title);
    }

    private static Integer parseIndex(String rawIndex) {
        try {
            return Integer.valueOf(rawIndex);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}