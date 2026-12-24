package com.sreejith.qa.steps;

import com.sreejith.qa.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Screenshot on failure + driver teardown after every scenario. */
public class Hooks {

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                byte[] png = ((TakesScreenshot) DriverFactory.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", scenario.getName());
                Path dir = Path.of("target", "screenshots");
                Files.createDirectories(dir);
                Files.write(dir.resolve(scenario.getName().replaceAll("[^A-Za-z0-9]+", "_") + ".png"), png);
            }
        } catch (IOException ignored) {
            // Screenshot is best-effort; never mask the real failure.
        } finally {
            DriverFactory.quitDriver();
        }
    }
}
