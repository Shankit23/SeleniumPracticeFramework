package org.selenium.POM.tests;

import org.selenium.POM.base.BaseTest;
import org.selenium.POM.dataproviders.MyDataProvider;
import org.selenium.POM.objects.Product;
import org.selenium.POM.pages.CartPage;
import org.selenium.POM.pages.HomePage;
import org.selenium.POM.pages.StorePage;
import org.selenium.POM.utils.JacksonUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;

public class AddToCartTest extends BaseTest {

    @Test
    public void addToCartFromStorePage() throws IOException {
        Product product = new Product(1215);
        CartPage cartPage = new StorePage(getDriver()).load().
                getProductThumbnail().clickAddToCartBtn(product.getName()).
                clickViewCart();
        Assert.assertEquals(cartPage.getProductName(), product.getName());
    }

    @Test(dataProvider = "getFeaturedProducts", dataProviderClass = MyDataProvider.class)
    public void addToCartFeaturedProducts(Product product){
       CartPage cartPage= new HomePage(getDriver()).load().
               getProductThumbnail().clickAddToCartBtn(product.getName()).
               clickViewCart();
        Assert.assertEquals(cartPage.getProductName(), product.getName());
    }

}
