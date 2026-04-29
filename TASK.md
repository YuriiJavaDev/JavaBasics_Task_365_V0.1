### Imagine you're creating a program for an automated announcement system that occasionally needs to pronounce standard phrases without any additional input.

#### You need to implement a simple action: displaying a fixed string to indicate the execution of some internal operation. Create a variable to store a reference to this action. This action should be implemented using a lambda expression that, when invoked, simply prints the phrase "Lambda without parameters!" After you define this action, invoke it to ensure the announcement is made.

```java
public class AnnouncementLauncherApp {
    public static void main(String[] args) {
        // Use the standard Runnable functional interface:
        // It has no parameters and no return value.
        
        // Call the action — the message will be printed to the screen.

    }
}
```
