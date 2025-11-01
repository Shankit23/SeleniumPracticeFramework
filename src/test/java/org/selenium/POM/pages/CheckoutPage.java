package org.selenium.POM.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.selenium.POM.base.BasePage;
import org.selenium.POM.objects.BillingAddress;
import org.selenium.POM.objects.User;

import java.util.Set;

public class CheckoutPage extends BasePage {
    private final By clickHereToLoginLink = By.className("showlogin");
    private final By userNameFld = By.id("username");
    private final By passwordFld = By.id("password");
    private final By loginBtn = By.name("login");
    private final By firstNameFld = By.id("billing_first_name");
    private final By lastNameFld = By.id("billing_last_name");
    private final By addressLineOneFld = By.id("billing_address_1");
    private final By billingCityFld = By.id("billing_city");
    private final By billingPostCodeFld = By.id("billing_postcode");
    private final By billingEmaliFld = By.id("billing_email");
    private final By placeOrderBtn = By.id("place_order");
    private final By successNotice = By.cssSelector(".woocommerce-notice");

    private final By overlay = By.cssSelector(".blockUI.blockOverlay");

    private final By countryDropDown = By.cssSelector(".billing_country");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage load(){
        load("/checkout/");
        return this;
    }

    public CheckoutPage enterFirstName(String firstName){
        WebElement e = waitForElementToBeVisible(firstNameFld);
                e.clear();
                e.sendKeys(firstName);
//        driver.findElement(firstNameFld).clear();
//        driver.findElement(firstNameFld).sendKeys(firstName);
        return this;
    }

    public CheckoutPage enterLastName(String lastName){
        WebElement e = waitForElementToBeVisible(lastNameFld);
        e.clear();
        e.sendKeys(lastName);
//        driver.findElement(lastNameFld).clear();
//        driver.findElement(lastNameFld).sendKeys(lastName);
        return this;
    }

    public CheckoutPage selectCountry(String countryName){
        Select select = new Select(driver.findElement(countryDropDown));
        select.selectByVisibleText(countryName);
        return this;
    }

    public CheckoutPage enterAddressLineOne(String addressLineOne){
        WebElement e = waitForElementToBeVisible(addressLineOneFld);
        e.clear();
        e.sendKeys(addressLineOne);
//        driver.findElement(addressLineOneFld).clear();
//        driver.findElement(addressLineOneFld).sendKeys(addressLineOne);
        return this;
    }

    public CheckoutPage enterCity(String city){
        WebElement e = waitForElementToBeVisible(billingCityFld);
        e.clear();
        e.sendKeys(city);
//        driver.findElement(billingCityFld).clear();
//        driver.findElement(billingCityFld).sendKeys(city);
        return this;
    }

    public CheckoutPage enterPostCode(String postCode){
        WebElement e = waitForElementToBeVisible(billingPostCodeFld);
        e.clear();
        e.sendKeys(postCode);
//        driver.findElement(billingPostCodeFld).clear();
//        driver.findElement(billingPostCodeFld).sendKeys(postCode);
        return this;
    }

    public CheckoutPage enterEmail(String email){
        WebElement e = waitForElementToBeVisible(billingEmaliFld);
        e.clear();
        e.sendKeys(email);
//        driver.findElement(billingEmaliFld).clear();
//        driver.findElement(billingEmaliFld).sendKeys(email);
        return this;
    }

    public CheckoutPage placeOrder() {
        waitForOverlaysToDisappear(overlay);
        driver.findElement(placeOrderBtn).click();
        return this;
    }

    public String getNotice(){
       return waitForElementToBeVisible(successNotice).getText();
//        return driver.findElement(successNotice).getText();
    }

    public CheckoutPage clickHereToLoginLink() {
        waitForElementToBeVisible(clickHereToLoginLink).click();
//        driver.findElement(clickHereToLoginLink).click();
        return this;
    }

    public CheckoutPage enterUserName(String userName){
        waitForElementToBeVisible(userNameFld).sendKeys(userName);
//        driver.findElement(userNameFld).sendKeys(userName);
        return this;
    }

    public CheckoutPage enterPassword(String password){
        waitForElementToBeVisible(passwordFld).sendKeys(password);
//        driver.findElement(passwordFld).sendKeys(password);
        return this;
    }

    public CheckoutPage clickLoginBtn(){
        waitForElementToBeVisible(loginBtn).click();
//        driver.findElement(loginBtn).click();
        return this;
    }

    public CheckoutPage login(User user){
        return enterUserName(user.getUsername()).enterPassword(user.getPassword()).clickLoginBtn();
    }

    public CheckoutPage getBillingAddress(BillingAddress billingAddress){
        return enterFirstName(billingAddress.getFirstName()).
                enterLastName(billingAddress.getLastName()).
                enterAddressLineOne(billingAddress.getAddressLineOne()).
                enterCity(billingAddress.getCity()).
                enterPostCode(billingAddress.getPostalCode()).
                enterEmail(billingAddress.getEmail());
    }

}
