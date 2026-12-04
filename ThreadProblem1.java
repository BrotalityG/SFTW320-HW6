//* *****************************************************************************
//* Class: ThreadProblem1
//* Author: Branden Stahl
//* Created: December 4, 2026
//* Modified: December 4, 2026 - Initial version.
//*
//* Purpose: Print zeros and ones concurrently in the order the threads run.
//*
//* Attributes:
//*   PRINT_COUNT - Number of digits printed by each thread.
//*
//* Methods:
//*   main - Start both printers and wait for them to finish.
//*   printDigit - Print the given digit the required number of times.
//* *****************************************************************************

public class ThreadProblem1 {
    private static final int PRINT_COUNT = 100;

    public static void main(String[] args) throws InterruptedException {
        Thread zeroPrinter = new Thread(() -> printDigit(0), "Zero Printer");
        Thread onePrinter = new Thread(() -> printDigit(1), "One Printer");

        zeroPrinter.start();
        onePrinter.start();
        zeroPrinter.join();
        onePrinter.join();
        System.out.println();
    }

    private static void printDigit(int digit) {
        for (int count = 0; count < PRINT_COUNT; count++) {
            System.out.print(digit);
        }
    }
}
