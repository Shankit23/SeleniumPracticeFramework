package org.selenium.POM.tests;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.selenium.POM.base.BaseTest;
import org.selenium.POM.objects.BillingAddress;
import org.selenium.POM.objects.Product;
import org.selenium.POM.objects.User;
import org.selenium.POM.pages.CartPage;
import org.selenium.POM.pages.CheckoutPage;
import org.selenium.POM.pages.HomePage;
import org.selenium.POM.pages.StorePage;
import org.selenium.POM.utils.ConfigLoader;
import org.selenium.POM.utils.JacksonUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.io.InputStream;

public class MyFirstTestCase extends BaseTest {


    @Description("Will be visible in allure reports as description of test case description")
    @Test(description = "Will be visible in allure as test case name")
    public void guestCheckoutUsingDirectBankTransfer() throws IOException {
//        BillingAddress billingAddress = new BillingAddress();
//        billingAddress.setFirstName("demo").
//                setLastName("user").
//                setAddressLineOne("San Francisco").
//                setCity("San Francisco").
//                setPostalCode("12100").
//                setEmail("kumarshankit0389@yopmail.com");

//        BillingAddress billingAddress = new BillingAddress("demo", "user", "San Frncsico","San Francisco", "12100", "askomdch@gmail.com");

//        BillingAddress billingAddress = new BillingAddress();

        BillingAddress billingAddress = JacksonUtils.deserializeJson("myBillingAddress.json", BillingAddress.class);
        Product product = new Product(1215);


        StorePage storePage = new HomePage(getDriver()).load().
                getMyHeader().
                navigateToStoreUsingMenu().
                search("Blue");
        Assert.assertEquals(storePage.getTitle(), "Search results: “Blue”");

        storePage.getProductThumbnail().clickAddToCartBtn(product.getName());
        CartPage cartPage = storePage.getProductThumbnail().clickViewCart();
        Assert.assertEquals(
                cartPage.getProductName(),
                product.getName()
        );
        CheckoutPage checkoutPage = cartPage.checkout();
        checkoutPage.
                getBillingAddress(billingAddress).
                placeOrder();
        Assert.assertEquals(checkoutPage.getNotice(), "Thank you. Your order has been received.");

    }

    @Test
    public void loginCheckoutUsingDirectBankTransfer() throws IOException {
        BillingAddress billingAddress = JacksonUtils.deserializeJson("myBillingAddress.json", BillingAddress.class);
        Product product = new Product(1215);
        User user = new User(ConfigLoader.getInstance().getUsername(),
                ConfigLoader.getInstance().getPassword());

        StorePage storePage = new HomePage(getDriver()).
                load().getMyHeader().navigateToStoreUsingMenu().
                search("Blue");
        Assert.assertEquals(storePage.getTitle(), "Search results: “Blue”");

        storePage.getProductThumbnail().clickAddToCartBtn(product.getName());

        CartPage cartPage = storePage.getProductThumbnail().clickViewCart();
        Assert.assertEquals(cartPage.getProductName(), product.getName());

        CheckoutPage checkoutPage = cartPage.checkout();
        checkoutPage.clickHereToLoginLink();

        checkoutPage.
                login(user).
                getBillingAddress(billingAddress).
                placeOrder();

        Assert.assertEquals(checkoutPage.getNotice(),
                "Thank you. Your order has been received."
        );
    }
}
