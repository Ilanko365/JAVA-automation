package com.framework.utils;

import com.framework.constants.FrameworkConstants;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtil {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private ScreenshotUtil() {
    }

    public static byte[] captureScreenshot(WebDriver driver, String scenarioName) {
        if (driver == null) {
            return new byte[0];
        }
        try {
            byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            String safeName = scenarioName.replaceAll("[^a-zA-Z0-9_-]", "_");
            String fileName = safeName + "_" + LocalDateTime.now().format(FORMATTER) + ".png";
            Path dir = Paths.get(FrameworkConstants.SCREENSHOTS_DIR);
            Files.createDirectories(dir);
            Path filePath = dir.resolve(fileName);
            Files.write(filePath, bytes);
            LoggerUtil.info("Saved failure screenshot: " + filePath);
            return bytes;
        } catch (IOException e) {
            LoggerUtil.error("Failed to save screenshot", e);
            return new byte[0];
        }
    }
}

