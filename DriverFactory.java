package com.tula.qa.application.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {
    private static WebDriver isDriver;
    private static WebDriver tulaDriver;

    public static WebDriver getISDriver() {
        if (isDriver == null) {
            isDriver = new ChromeDriver();
            isDriver.manage().window().maximize();
        }
        return isDriver;
    }

    public static WebDriver getTULADriver() {
        if (tulaDriver == null) {
            tulaDriver = new ChromeDriver();
            tulaDriver.manage().window().maximize();
        }
        return tulaDriver;
    }

    public static void quitAll() {
        if (isDriver != null) {
            isDriver.quit();
            isDriver = null;
        }
        if (tulaDriver != null) {
            tulaDriver.quit();
            tulaDriver = null;
        }
    }
}
