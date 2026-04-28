package com.yurii.pavlenko.app;

/**
 * Demonstrates the simplest form of lambda expressions in Java.
 */
public class AnnouncementLauncherApp {

    public static void main(String[] args) {
        // We use Runnable because its method run() has no parameters: void run()
        // Syntax: () -> logic
        Runnable announcement = () -> System.out.println("Lambda without parameters!");

        // To execute the code inside the lambda, we call the interface method
        announcement.run();
    }
}