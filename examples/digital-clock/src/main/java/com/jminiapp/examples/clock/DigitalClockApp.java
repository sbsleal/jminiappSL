package com.jminiapp.examples.clock;

import com.jminiapp.core.api.JMiniApp;
import com.jminiapp.core.api.JMiniAppConfig;
import com.jminiapp.core.engine.JMiniAppRunner;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * A simple Digital Clock built with the JMiniApp framework.
 * It demonstrates the basic lifecycle: Initialize -> Run -> Shutdown.
 */
public class DigitalClockApp extends JMiniApp {
    private boolean running;
    private Scanner scanner;

    // Constructor required by the framework
    public DigitalClockApp(JMiniAppConfig config) {
        super(config);
    }

    @Override
    protected void initialize() {
        System.out.println("Initializing Digital Clock...");
        this.running = true;
        this.scanner = new Scanner(System.in);
    }

    @Override
    protected void run() {
        System.out.println("=== DIGITAL CLOCK STARTED ===");
        System.out.println("Press 'Enter' to refresh time. Type 'exit' to stop.");

        // Main application loop
        while (running) {
            String input = scanner.nextLine();

            if ("exit".equalsIgnoreCase(input.trim())) {
                running = false;
            } else {
                showTime();
            }
        }
    }

    @Override
    protected void shutdown() {
        System.out.println("Shutting down clock...");
        scanner.close();
        System.out.println("Goodbye! (Clock Stopped)");
    }

    // Helper method to display current time
    private void showTime() {
        LocalTime now = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println(">>> CURRENT TIME: " + now.format(formatter));
    }

    /**
     * Entry point.
     * Required so the pom.xml knows how to start this specific app.
     */
    public static void main(String[] args) {
        JMiniAppRunner.run(DigitalClockApp.class, args);
    }
}