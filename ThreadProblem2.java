//* *****************************************************************************
//* Class: ThreadProblem2
//* Author: Branden Stahl
//* Created: December 4, 2026
//* Modified: December 4, 2026 - Initial version.
//*
//* Purpose: Print all zeros before the thread that prints ones starts.
//*
//* Attributes:
//*   PRINT_COUNT - Number of digits printed by each thread.
//*
//* Methods:
//*   main - Start the zero printer and wait for it before starting the one printer.
//*   printDigit - Print the given digit the required number of times.
//* *****************************************************************************

public class ThreadProblem2 {
    private static final int PRINT_COUNT = 100;

    public static void main(String[] args) throws InterruptedException {
        Thread zeroPrinter = new Thread(() -> printDigit(0), "Zero Printer");
        Thread onePrinter = new Thread(() -> printDigit(1), "One Printer");

        zeroPrinter.start();
        zeroPrinter.join();
        onePrinter.start();
        onePrinter.join();
        System.out.println();
    }

    private static void printDigit(int digit) {
        for (int count = 0; count < PRINT_COUNT; count++) {
            System.out.print(digit);
        }
    }
}
