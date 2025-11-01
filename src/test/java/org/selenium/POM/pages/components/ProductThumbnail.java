package org.selenium.POM.pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.selenium.POM.base.BasePage;
import org.selenium.POM.pages.CartPage;
import org.selenium.POM.pages.HomePage;

public class ProductThumbnail extends BasePage {

    private final By viewCart = By.cssSelector("a[title='View cart']");

    public ProductThumbnail(WebDriver driver) {
        super(driver);
    }

    private By getAddToCartBtnElement(String productName){
        return By.cssSelector("a[aria-label='Add “"+ productName +"” to your cart']");
    }

    public ProductThumbnail clickAddToCartBtn(String productName){
        By addToCartBtn = getAddToCartBtnElement(productName);
        driver.findElement(addToCartBtn).click();
        return this;
    }

    public CartPage clickViewCart(){
        waitForElementToBeVisible(viewCart).click();
//        driver.findElement(viewCart).click();
        return new CartPage(driver);
    }
}
