package DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemowebShop_POM.Addresses_Page;

public class TC_002_Verify_User_Is_Able_To_Delete_Address_Or_Not_Test extends BaseTest {
	@Test
	public void deleteAddress() throws InterruptedException, IOException {
		webDriverUtil.javaScriptClick(driver, homePage.getAddressesBtn());
		
		Addresses_Page addressesPage=new Addresses_Page(driver);
		addressesPage.getDeleteBtn().get(0).click();
		
		webDriverUtil.javaScriptConfirmationPopup(driver);
		Thread.sleep(3000);
		driver.navigate().refresh();
		
		webDriverUtil.captureWebPageScreenshot(driver);
		

}
}