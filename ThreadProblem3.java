//* *****************************************************************************
//* Class: ThreadProblem3
//* Author: Branden Stahl
//* Created: December 4, 2026
//* Modified: December 4, 2026 - Initial version.
//*
//* Purpose: Print zeros and ones concurrently while keeping their counts within three.
//*
//* Attributes:
//*   PRINT_COUNT - Number of digits printed by each thread.
//*   MAX_LEAD - Maximum number of digits either printer may be ahead.
//*
//* Methods:
//*   main - Set up the print permits and start both printers.
//*   printDigit - Print each digit when permitted and give the other printer a permit.
//* *****************************************************************************

import java.util.concurrent.Semaphore;

public class ThreadProblem3 {
    private static final int PRINT_COUNT = 100;
    private static final int MAX_LEAD = 3;

    public static void main(String[] args) throws InterruptedException {
        Semaphore zeroPermits = new Semaphore(MAX_LEAD);
        Semaphore onePermits = new Semaphore(MAX_LEAD);
        Thread zeroPrinter = new Thread(() -> printDigit(0, zeroPermits, onePermits), "Zero Printer");
        Thread onePrinter = new Thread(() -> printDigit(1, onePermits, zeroPermits), "One Printer");

        zeroPrinter.start();
        onePrinter.start();
        zeroPrinter.join();
        onePrinter.join();
        System.out.println();
    }

    private static void printDigit(int digit, Semaphore ownPermits, Semaphore otherPermits) {
        for (int count = 0; count < PRINT_COUNT; count++) {
            ownPermits.acquireUninterruptibly();
            System.out.print(digit);
            otherPermits.release();
        }
    }
}
