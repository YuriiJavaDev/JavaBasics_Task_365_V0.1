# Announcement System: Parameterless Lambdas (JavaBasics_Task_365_V0.1)

## 📖 Description
Functional programming in Java isn't always about processing data; sometimes it's simply about encapsulating a block of code to be executed later. This project demonstrates **Parameterless Lambda Expressions** using the standard `Runnable` interface. Since the `run()` method in `Runnable` takes no arguments and returns `void`, the lambda syntax is stripped down to its most basic form: `() -> { logic }`. This approach is fundamental for task scheduling and defining simple executable actions within an application.

## 📋 Requirements Compliance
- **Standard Interface**: Utilized `java.lang.Runnable` as the functional contract.
- **Empty Parameter Syntax**: Implemented the `() -> ...` syntax for actions requiring no input.
- **Encapsulated Execution**: Verified that the stored action can be invoked multiple times via the `.run()` method.
- **Minimalist Design**: Proven that functional interfaces can simplify trivial tasks like printing constant phrases.

## 🚀 Architectural Stack
- Java 8+ (Functional Interfaces, Runnable, Parameterless Lambdas)

## 🏗️ Implementation Details
- **Runnable**: The core functional interface for parameterless actions.
- **AnnouncementLauncherApp**: The entry point demonstrating lambda initialization and invocation.

## 📋 Expected result
```text
Lambda without parameters!
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_365/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── AnnouncementLauncherApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

public class AnnouncementLauncherApp {

    public static void main(String[] args) {

        Runnable announcement = () -> System.out.println("Lambda without parameters!");

        announcement.run();
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
