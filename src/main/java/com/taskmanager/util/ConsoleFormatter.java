package com.taskmanager.util;

public class ConsoleFormatter {
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_BOLD = "\u001B[1m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_BLUE = "\u001B[34m";
    private static final String ANSI_CYAN = "\u001B[36m";

    public static void printHeader(String text) {
        System.out.println("\n" + ANSI_BOLD + ANSI_BLUE + "=".repeat(80) + ANSI_RESET);
        System.out.println(ANSI_BOLD + ANSI_CYAN + text + ANSI_RESET);
        System.out.println(ANSI_BOLD + ANSI_BLUE + "=".repeat(80) + ANSI_RESET + "\n");
    }

    public static void printSubHeader(String text) {
        System.out.println("\n" + ANSI_BOLD + ANSI_YELLOW + text + ANSI_RESET);
        System.out.println(ANSI_YELLOW + "-".repeat(60) + ANSI_RESET);
    }

    public static void printSuccess(String text) {
        System.out.println(ANSI_GREEN + "✓ " + text + ANSI_RESET);
    }

    public static void printWarning(String text) {
        System.out.println(ANSI_YELLOW + "⚠ " + text + ANSI_RESET);
    }

    public static void printError(String text) {
        System.out.println(ANSI_RED + "✗ " + text + ANSI_RESET);
    }

    public static void printInfo(String text) {
        System.out.println(ANSI_CYAN + "ℹ " + text + ANSI_RESET);
    }

    public static void printSeparator() {
        System.out.println(ANSI_BLUE + "-".repeat(80) + ANSI_RESET);
    }
}
