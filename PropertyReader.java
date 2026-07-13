package com.tula.qa.application.utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertyReader {
    static Properties properties = new Properties();
    InputStream inputStream;

    public PropertyReader() {
        loadProperties();
    }

    public static String getReportConfigPath() {
        String reportConfigPath = properties.getProperty("reportConfigPath");
        if (reportConfigPath != null) return reportConfigPath;
        else
            throw new RuntimeException("Report Config Path not specified in the Configuration.properties file for the Key:reportConfigPath");
    }

    private void loadProperties() {
        try {
            inputStream = new FileInputStream("src/main/resources/properties/config.properties");
            properties.load(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String readProperty(String key) {
        return properties.getProperty(key);
    }
    private static final String FILE_PATH = "src/main/resources/TenderReference.properties";

    // Store Tender Reference Number
    public static void storeTenderReferenceNo(String referenceNo) {
        try {
            Properties prop = new Properties();

            FileInputStream fis = new FileInputStream(FILE_PATH);
            prop.load(fis);
            fis.close();

            prop.setProperty("TenderReferenceNo", referenceNo);

            FileOutputStream fos = new FileOutputStream(FILE_PATH);
            prop.store(fos, "Generated Tender Reference Number");
            fos.close();

            System.out.println("Tender Reference Stored : " + referenceNo);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static String getTenderReferenceNo(String referenceNo) {
        try {
            Properties prop = new Properties();

            FileInputStream fis = new FileInputStream(FILE_PATH);
            prop.load(fis);
            fis.close();

            return prop.getProperty("TenderReferenceNo");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


}
