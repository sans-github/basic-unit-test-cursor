# Setup Guide for Basic Unit Test Demo

## Prerequisites Installation

### Option 1: Install Java and Maven via Homebrew (Recommended)

1. **Install Homebrew** (if not already installed):
   ```bash
   /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
   ```

2. **Install Java 11 or higher**:
   ```bash
   brew install openjdk@17
   ```

3. **Set JAVA_HOME** (add to your ~/.zshrc or ~/.bash_profile):
   ```bash
   echo 'export JAVA_HOME=$(/usr/libexec/java_home)' >> ~/.zshrc
   echo 'export PATH=$JAVA_HOME/bin:$PATH' >> ~/.zshrc
   source ~/.zshrc
   ```

4. **Install Maven**:
   ```bash
   brew install maven
   ```

5. **Verify installation**:
   ```bash
   java -version
   mvn -version
   ```

### Option 2: Install via SDKMAN! (Alternative)

1. **Install SDKMAN!**:
   ```bash
   curl -s "https://get.sdkman.io" | bash
   source "$HOME/.sdkman/bin/sdkman-init.sh"
   ```

2. **Install Java and Maven**:
   ```bash
   sdk install java 17.0.2-open
   sdk install maven 3.9.5
   ```

3. **Set default versions**:
   ```bash
   sdk default java 17.0.2-open
   sdk default maven 3.9.5
   ```

### Option 3: Manual Installation

1. **Download Java** from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
2. **Download Maven** from [Apache Maven](https://maven.apache.org/download.cgi)
3. Follow the installation instructions for your OS

## Alternative: Run Without Maven

If you prefer not to install Maven, you can run the project using just Java and an IDE:

### Using IntelliJ IDEA
1. Download [IntelliJ IDEA Community Edition](https://www.jetbrains.com/idea/download/) (free)
2. Open the project folder
3. IntelliJ will automatically detect it as a Maven project
4. Run tests by right-clicking on test files or using Ctrl+Shift+F10

### Using VS Code
1. Install [VS Code](https://code.visualstudio.com/)
2. Install the "Extension Pack for Java" extension
3. Open the project folder
4. VS Code will automatically detect Maven and provide test running capabilities

### Using Eclipse
1. Download [Eclipse IDE for Java Developers](https://www.eclipse.org/downloads/)
2. Import the project as a Maven project
3. Run tests from the JUnit view

## Project Structure

After setup, your project structure should look like this:
```
basic-unit-test/
├── pom.xml                                    # Maven configuration
├── src/
│   ├── main/java/com/example/
│   │   └── Calculator.java                    # Simple Calculator class with add() method
│   └── test/java/com/example/
│       ├── CalculatorTestV1.java             # V1: Basic test
│       ├── CalculatorTestV2.java             # V2: Better scenario coverage
│       └── CalculatorTestV3.java             # V3: ParameterizedTest
├── README.md                                  # Project documentation
├── SETUP.md                                   # This setup guide
└── .gitignore                                 # Git ignore file
```

## Running the Project

### With Maven (after installation)
```bash
# Build the project
mvn clean compile

# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=CalculatorTestV1
mvn test -Dtest=CalculatorTestV2
mvn test -Dtest=CalculatorTestV3
```

### Without Maven (using IDE)
1. Open the project in your preferred IDE
2. Navigate to the test files in `src/test/java/com/example/`
3. Right-click on test methods or classes and select "Run Test"

## Troubleshooting

### Common Issues

1. **"command not found: java"**
   - Java is not installed or not in PATH
   - Solution: Follow the Java installation steps above

2. **"command not found: mvn"**
   - Maven is not installed or not in PATH
   - Solution: Follow the Maven installation steps above

3. **Permission denied errors**
   - Run `chmod +x` on downloaded scripts
   - Use `sudo` for system-wide installations

4. **JAVA_HOME not set**
   - Add JAVA_HOME to your shell profile
   - Restart your terminal after making changes

### Getting Help

- **Java**: [Oracle Java Documentation](https://docs.oracle.com/en/java/)
- **Maven**: [Apache Maven Documentation](https://maven.apache.org/guides/)
- **JUnit 5**: [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- **Homebrew**: [Homebrew Documentation](https://docs.brew.sh/)

## Next Steps

After successful setup:
1. Read the main [README.md](README.md) to understand the project
2. Run the tests to see the different approaches in action
3. Experiment with adding more test cases using ParameterizedTest
4. Explore the differences between test coverage and scenario coverage
