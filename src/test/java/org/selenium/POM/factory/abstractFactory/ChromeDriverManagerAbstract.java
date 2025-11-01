package org.selenium.POM.factory.abstractFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeDriverManagerAbstract extends DriverManagerAbstract{

    @Override
    protected void startDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
}
