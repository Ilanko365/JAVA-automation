package com.framework.reporting;

import com.framework.constants.FrameworkConstants;
import com.framework.utils.LoggerUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public final class ReportManager {

    private ReportManager() {
    }

    public static void initReportDirectories() {
        try {
            Files.createDirectories(Paths.get(FrameworkConstants.REPORTS_DIR));
            Files.createDirectories(Paths.get(FrameworkConstants.SCREENSHOTS_DIR));
            Files.createDirectories(Paths.get(FrameworkConstants.LOGS_DIR));
        } catch (IOException e) {
            LoggerUtil.error("Failed to create report directories", e);
        }
    }
}

