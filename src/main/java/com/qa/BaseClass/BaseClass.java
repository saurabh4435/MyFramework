package com.qa.BaseClass;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qa.pagelayer.LoginPage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    public static WebDriver driver;
    public static Properties prop;
   public static LoginPage loginPage;
    // ===============================
    // Load config.properties
    // ===============================
    public void loadProperties() throws IOException {

        prop = new Properties();

        java.io.InputStream stream = getClass()
                .getClassLoader()
                .getResourceAsStream("config.properties");

        if (stream == null) {
            throw new RuntimeException("config.properties file NOT found");
        }

        prop.load(stream);
    }

    // ===============================
    // Browser Initialization
    // ===============================
    public void initialization() {

        String browser = prop.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();

        } else if (browser.equalsIgnoreCase("firefox")) {

            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(
                        Integer.parseInt(prop.getProperty("implicitWait"))
                )
        );

        driver.get(prop.getProperty("url")); 
    }

    // ===============================
    // Setup (runs before every test)
    // ===============================
    @BeforeMethod
    public void setup() throws IOException {

        loadProperties();
        initialization();
        
        // Auto Login
        LoginPage loginPage = new LoginPage();
    //    loginPage.loginToApplication();
    }

    // ===============================
    // TearDown
   
//    @AfterMethod
//    public void tearDown() {
//
//        if (driver != null) {
//            driver.quit();
//        }
//    }

    // ===============================
    // Driver Getter
    // ===============================
    public static WebDriver getDriver() {
        return driver;
    }
    
     
}