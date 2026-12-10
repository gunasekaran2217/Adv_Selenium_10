package DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemowebShop_POM.Book_Page;
import Com.DemowebShop_POM.CheckOut_Page;
import Com.DemowebShop_POM.ShoppingCart_Page;

public class TC_003_Verify_User_Is_Able_To_Place_Order_Or_Not_Test extends BaseTest {
	@Test
	public void placeOrder() throws IOException, InterruptedException {
    homePage.getSearchTextField().sendKeys(fileutil.readDataFromPropertyFile("productName"));
    homePage.getSearchBtn().click();
    
    Book_Page bookPage=new Book_Page(driver);
    webDriverUtil.javaScriptClick(driver, bookPage.getAddToCartBtn());
    bookPage.getShoppingCartBtn().click();
    
    ShoppingCart_Page cartPage=new ShoppingCart_Page(driver);
    Thread.sleep(3000);
    cartPage.getTermsOfServiceCheckBox().click();
    cartPage.getCheckOutBtn().click();
    
    CheckOut_Page checkOPage=new CheckOut_Page(driver);
    checkOPage.getContinueBtn().get(0).click();
    checkOPage.getContinueBtn().get(1).click();
    checkOPage.getContinueBtn().get(2).click();
    checkOPage.getContinueBtn().get(3).click();
    checkOPage.getContinueBtn().get(4).click();
    
    checkOPage.getConfirmBtn().click();
    checkOPage.getOrderDetailsLink().click();
    
}
}