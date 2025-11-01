package org.selenium.POM.factory.abstractFactory;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FireFoxDriverManagerAbstract extends DriverManagerAbstract{

    @Override
    protected void startDriver() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }
}
