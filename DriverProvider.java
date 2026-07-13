package com.tula.qa.application.utils;

import com.cucumber.listener.Reporter;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class DriverProvider {
    public static WebDriver driver;

    @Before()
    public void setUp() throws IOException, CsvException {
        PropertyReader propertyReader = new PropertyReader();
        if (propertyReader.readProperty("browser").equals("chrome")) {
            String driverpath = System.getProperty("user.dir");
            System.out.println(driverpath);
            System.setProperty("webdriver.chrome.driver", driverpath + "\\src\\main\\resources\\drivers\\Chromedriver 148.exe");
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
            driver.manage().window().maximize();
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
            String File = "src/main/resources/file/URL.csv";
            CSVReader reader = new CSVReader(new FileReader(File));
            List<String[]> data = reader.readAll();
            for (int i = 1; i < 2; i++) {
                String[] row = data.get(i);
                String URL = row[0];
                driver.get(URL);
                // driver.get(propertyReader.readProperty("url"));
            }
        } else {
            driver.quit();
            driver = null;
        }
    }

    @After()
    public void tearDown(Scenario scenario) throws InterruptedException, IOException {
        if (scenario.isFailed()) {
            String screenshotName = scenario.getName().replaceAll(" ", "_");
            File destinationPath = new File(System.getProperty("user.dir") + "/target/html/" + screenshotName + ".png");
            BufferedImage screenshotImage = new AShot().shootingStrategy(ShootingStrategies.viewportPasting(1000)).takeScreenshot(driver).getImage();
            ImageIO.write(screenshotImage, "PNG", destinationPath);
            Reporter.addScreenCaptureFromPath(destinationPath.toString());
            Thread.sleep(2000);
        }else{
            String screenshotName = scenario.getName().replaceAll(" ", "_");
            File destinationPath = new File(System.getProperty("user.dir") + "/target/html/" + screenshotName + ".png");
            BufferedImage screenshotImage = new AShot().shootingStrategy(ShootingStrategies.viewportPasting(1000)).takeScreenshot(driver).getImage();
            ImageIO.write(screenshotImage, "PNG", destinationPath);
            Reporter.addScreenCaptureFromPath(destinationPath.toString());
            Thread.sleep(2000);

        }if (driver != null) {
            driver.close();
            driver.quit();
        }

  }

}