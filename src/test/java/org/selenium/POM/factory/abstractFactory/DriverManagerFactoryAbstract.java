package org.selenium.POM.factory.abstractFactory;

import org.selenium.POM.constants.DriverType;
import org.selenium.POM.factory.ChromeDriverManager;
import org.selenium.POM.factory.DriverManager;
import org.selenium.POM.factory.FireFoxDriverManager;

public class DriverManagerFactoryAbstract {

    public static DriverManagerAbstract getManager(DriverType driverType) {
        switch (driverType) {
            case CHROME -> {
                return new ChromeDriverManagerAbstract();
            }
            case FIREFOX -> {
                return new FireFoxDriverManagerAbstract();
            }
            default -> throw new IllegalStateException("Unexpected Value " + driverType);
        }
    }

}
