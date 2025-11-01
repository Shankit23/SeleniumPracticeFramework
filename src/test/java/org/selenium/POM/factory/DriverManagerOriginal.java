package org.selenium.POM.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.selenium.POM.constants.DriverType;

public class DriverManagerOriginal {
    public WebDriver initializeDriver(String browser){
        WebDriver driver;
        switch (DriverType.valueOf(browser)) {
            case CHROME ->{
                driver = new ChromeDriver();
            }
            case FIREFOX ->{
                driver = new FirefoxDriver();
            }
            default -> throw new IllegalArgumentException("Invalid browser name " + browser);
        }
        driver.manage().window().maximize();
        return driver;
    }

}
