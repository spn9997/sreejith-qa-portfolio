# ShopKart Selenium BDD Test Suite

End-to-end UI tests for the ShopKart demo store on **Sreejith P N's QA portfolio website**,
written the way I write production suites at work:

- **Selenium WebDriver + Java 17** with the **Page Object Model**
- **Cucumber BDD** (Gherkin feature files + step definitions)
- **TestNG** runner, **Maven** build
- Explicit waits everywhere (no `Thread.sleep`), screenshot on failure
- **GitHub Actions** workflow running the suite headless on every push

## Scenarios covered

1. Invalid login shows an error, store stays hidden
2. Valid login opens the catalogue (6 products)
3. Search filters the catalogue
4. Search with no match shows the empty state
5. Add to cart updates count and total
6. Checkout validation, then successful order placement

## Run it

Requirements: JDK 17+, Maven, Chrome.

```bash
cd selenium-project
mvn test
```

By default the suite opens `../index.html` (the portfolio page) as a local file.
Point it at the hosted site instead with:

```bash
mvn test -Dbase.url=https://your-portfolio-url.example
# watch it run in a real browser window:
mvn test -Dheadless=false
```

Reports land in `target/cucumber-report.html`; failure screenshots in `target/screenshots/`.

## Layout

```
src/test/java/com/sreejith/qa/
  pages/    LoginPage, StorePage        (Page Objects)
  steps/    ShopKartSteps, Hooks        (step definitions, screenshot-on-failure)
  runners/  TestRunner                  (TestNG + Cucumber)
  utils/    DriverFactory               (headless Chrome setup)
src/test/resources/
  features/shopkart.feature
  testng.xml
.github/workflows/selenium.yml          (CI)
```
