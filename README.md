# JavaFX Application

A simple JavaFX application project using Maven.

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Project Structure

```
javafx2/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── com/
                └── example/
                    └── javafxapp/
                        └── Main.java
```

## Running the Application

### Using Maven

Run the application using the JavaFX Maven plugin:

```bash
mvn clean javafx:run
```

### Using Java directly

First, compile the project:

```bash
mvn clean compile
```

Then run with Java (adjust module path as needed):

```bash
java --module-path <path-to-javafx-sdk>/lib --add-modules javafx.controls,javafx.fxml -cp target/classes com.example.javafxapp.Main
```

## Building

To build a JAR file:

```bash
mvn clean package
```

## IDE Setup

### IntelliJ IDEA
1. Open the project
2. Maven should automatically import dependencies
3. Run the `Main` class directly or use the Maven goal `javafx:run`

### Eclipse
1. Import as Maven project
2. Install e(fx)clipse plugin for JavaFX support
3. Run the `Main` class

### VS Code
1. Install Java Extension Pack
2. Open the project folder
3. Run the `Main` class

## Features

- Basic JavaFX application structure
- Maven dependency management
- JavaFX 21 support
- Ready to extend with your own UI components

## Next Steps

- Add more UI components
- Create FXML files for UI design
- Add CSS styling
- Implement controllers for MVC pattern

