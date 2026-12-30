# Java Selenium Framework — Beginner Practice

## 1. Prerequisites
Install JDK 17 or newer, Maven 3.9+, and Chrome (or Firefox/Edge). Set JAVA_HOME and add Maven to PATH. Verify with `java -version` and `mvn -version`. Internet access is required for dependencies, Selenium Manager and the public demo website. Versions are pinned for reproducibility, not claimed to be latest.

## 2. Import
Eclipse: File > Import > Maven > Existing Maven Projects > select extracted project folder > Finish.
IntelliJ: File > Open > select the folder or pom.xml > load Maven project.

## 3. Run
Open a terminal in the folder containing pom.xml. Run `mvn clean test`.
For Edge: `mvn clean test -Dbrowser=edge`. For Firefox: `mvn clean test -Dbrowser=firefox`.
Alternatively install the TestNG IDE plugin and run testng.xml as a TestNG suite.

## 4. Test cases
The public SauceDemo practice website is used with its public demo credentials.
- validLogin: checks Products heading after login.
- invalidLogin: checks invalid credentials error.
- emptyCredentials: checks required username error.

## 5. Framework flow
Maven > testng.xml > LoginTest > BaseTest setup > LoginPage / InventoryPage > Assert > teardown.
BaseTest opens a fresh browser per test and closes it even after failure. ConfigReader reads properties. Page objects store locators and actions. Tests contain assertions. Explicit waits replace Thread.sleep. ScreenshotUtils captures failures before closing the browser.

## 6. Results
After Maven execution, open target/surefire-reports/index.html for the TestNG report (or inspect XML/TXT files in that directory). Failed-test screenshots are in target/screenshots. To practice screenshots, temporarily change the expected title in validLogin and rerun, then restore it.

## 7. Build from scratch yourself
Create a Maven project; add Selenium and TestNG dependencies; create config.properties; write ConfigReader; create BaseTest; inspect page locators; write page classes; write tests; add testng.xml; add screenshot utility; run and review reports.

Next exercises: add cart tests, add TestNG DataProvider, add logging and Jenkins. This is a simple sequential POM framework, not a parallel or hybrid framework.

Verification: source supplied as a starter project; browser execution has not been verified in the generation environment. The external website may change.

## Cucumber BDD extension

The default `mvn clean test` runs both traditional TestNG tests and BDD scenarios (three of each). Run only BDD with `mvn clean test -DsuiteFile=bdd-testng.xml`. Run only smoke BDD scenarios with `mvn clean test -DsuiteFile=bdd-testng.xml -Dcucumber.filter.tags=@smoke`.

- `features/Login.feature`: Gherkin Given/When/Then, Background, Scenario Outline, Examples and tags.
- `stepdefinitions/LoginSteps.java`: maps Gherkin steps to reusable page objects and assertions.
- `hooks/Hooks.java`: creates and closes a browser per scenario; attaches failure screenshots to Cucumber reports.
- `runners/TestRunner.java`: connects Cucumber with TestNG.
- `base/DriverFactory.java`: shared browser creation for both approaches.
- Reports: `target/cucumber-report.html`, `target/cucumber-report.json`, and `target/surefire-reports/`.

In Eclipse, import as an Existing Maven Project, then run `bdd-testng.xml` as a TestNG Suite. The Cucumber Eclipse plugin is optional for feature-file editing. JDK 17, Maven, an installed browser and internet access to SauceDemo and Maven repositories are required. Dependencies are pinned example versions, not necessarily the latest. Browser execution has not been verified in the creation environment.

## Jenkins CI Integration
- Automatic build execution using Poll SCM.
- TestNG and Cucumber BDD execution.
- HTML report publishing.
- Automated test result tracking.
