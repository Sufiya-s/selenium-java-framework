# Selenium Java Framework

A Maven-based UI test automation framework using **Selenium 4**, **TestNG**, the **Page Object Model**, **ExtentReports**, and **Log4j2**, with a ready-to-use **GitHub Actions** pipeline.

The sample tests run against the public practice site [the-internet.herokuapp.com](https://the-internet.herokuapp.com/login), so everything works out of the box.

## Tech stack

| Concern | Tool |
|---|---|
| Browser automation | Selenium 4.27 (drivers managed automatically by Selenium Manager) |
| Test runner | TestNG 7.10 |
| Build | Maven (Java 17+) |
| Reporting | ExtentReports (HTML) + TestNG default reports |
| Logging | Log4j2 |
| CI | GitHub Actions |

## Project structure

```
.
├── pom.xml
├── testng.xml                      # suite definition (parallel by method)
├── .github/workflows/ci.yml        # CI pipeline
└── src
    ├── main/java/com/framework
    │   ├── config/ConfigReader.java        # config.properties + -D overrides
    │   ├── driver/DriverFactory.java       # thread-safe WebDriver creation
    │   ├── pages/                          # Page Objects (BasePage, LoginPage, SecureAreaPage)
    │   └── utils/ScreenshotUtils.java
    └── test
        ├── java/com/framework
        │   ├── base/BaseTest.java          # setup / teardown
        │   ├── listeners/TestListener.java # Extent report + screenshot on failure
        │   └── tests/LoginTest.java        # sample tests (incl. data-driven)
        └── resources
            ├── config.properties
            └── log4j2.xml
```

## Prerequisites

- JDK 17 or newer
- Maven 3.8+
- Chrome, Firefox, or Edge installed

## Running the tests

```bash
# default: Chrome, visible browser
mvn clean test

# headless Chrome
mvn clean test -Dheadless=true

# another browser
mvn clean test -Dbrowser=firefox
mvn clean test -Dbrowser=edge

# a different base URL
mvn clean test -Dbase.url=https://your-app.example.com
```

## Output

| What | Where |
|---|---|
| Extent HTML report | `reports/extent-report.html` |
| Failure screenshots | `screenshots/` |
| Log file | `logs/automation.log` |
| TestNG reports | `target/surefire-reports/` |

## Adding a new test

1. Create a page class in `src/main/java/com/framework/pages/` extending `BasePage`. Keep locators as `private static final By` fields and expose actions as methods.
2. Create a test class in `src/test/java/com/framework/tests/` extending `BaseTest`.
3. Register the class in `testng.xml`.

## Configuration

Defaults live in `src/test/resources/config.properties`. Any property can be overridden at run time with `-Dkey=value`.

## Pushing to GitHub

```bash
git init
git add .
git commit -m "Initial commit: Selenium Java framework"
git branch -M main
git remote add origin https://github.com/<your-username>/<your-repo>.git
git push -u origin main
```

Once pushed, the workflow in `.github/workflows/ci.yml` runs the suite on every push and pull request, and uploads the reports as a build artifact.
