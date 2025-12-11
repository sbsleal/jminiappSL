# Digital Clock Tutorial

In this tutorial, we will build a simple **Digital Clock** console application using the **JMiniApp Framework**.

## Goal

We want to create an application that demonstrates the framework's **Lifecycle** methods:
1.  **Initialize**: Set up the clock resources.
2.  **Run**: Execute the main loop to display time.
3.  **Shutdown**: Clean up resources properly.

## Step 1: Project Structure

First, create a new folder structure inside `examples/`:
`examples/digital-clock/src/main/java/com/jminiapp/examples/clock/`

Then, create the Java file `DigitalClockApp.java` inside that folder.

## Step 2: The Java Code

We extend the `JMiniApp` base class. This requires us to implement `initialize`, `run`, and `shutdown`.

```java
package com.jminiapp.examples.clock;

import com.jminiapp.core.api.JMiniApp;
import com.jminiapp.core.api.JMiniAppConfig;
import com.jminiapp.core.engine.JMiniAppRunner;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DigitalClockApp extends JMiniApp {
    private boolean running;
    private Scanner scanner;

    public DigitalClockApp(JMiniAppConfig config) {
        super(config);
    }

    @Override
    protected void initialize() {
        System.out.println("Initializing Digital Clock...");
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    @Override
    protected void run() {
        System.out.println("=== DIGITAL CLOCK ===");
        System.out.println("Press 'Enter' to refresh time. Type 'exit' to stop.");

        while (running) {
            String input = scanner.nextLine();
            if ("exit".equalsIgnoreCase(input.trim())) {
                running = false;
            } else {
                LocalTime now = LocalTime.now();
                System.out.println(">>> " + now.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
            }
        }
    }

    @Override
    protected void shutdown() {
        System.out.println("Clock stopped. Goodbye!");
        scanner.close();
    }
    
    public static void main(String[] args) {
        JMiniAppRunner.run(DigitalClockApp.class, args);
    }
}
## Step 3: Configuration (pom.xml)
You need a pom.xml file in the examples/digital-clock/ folder to manage dependencies. Ensure the mainClass is set to: com.jminiapp.examples.clock.DigitalClockApp

Conclusion
By extending JMiniApp, we created a functional console application that automatically handles configuration and lifecycle management, allowing us to focus on the business logic.