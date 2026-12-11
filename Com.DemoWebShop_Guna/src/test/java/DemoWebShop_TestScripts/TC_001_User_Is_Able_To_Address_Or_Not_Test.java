package DemoWebShop_TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemowebShop_POM.Addresses_Page;
import Com.DemowebShop_POM.NewAddress_Page;

public class TC_001_User_Is_Able_To_Address_Or_Not_Test extends BaseTest {
	@Test
	public void addAddress() throws EncryptedDocumentException, IOException, InterruptedException {
		System.out.println("Add address");
		webDriverUtil.javaScriptClick(driver, homePage.getAddressesBtn());

		Addresses_Page AddressPage = new Addresses_Page(driver);
		webDriverUtil.javaScriptClick(driver, AddressPage.getAddNewBtn());

		NewAddress_Page addAddressPage = new NewAddress_Page(driver);
		addAddressPage.getFirstNameTextField().sendKeys(fileutil.readDataFromExcelFile("Sheet1", 1, 0));
		addAddressPage.getLastNameTextField().sendKeys(fileutil.readDataFromExcelFile("Sheet1", 1, 1));
		addAddressPage.getEmailTextField().sendKeys(fileutil.readDataFromExcelFile("Sheet1", 1, 2));

		webDriverUtil.selectByVisibleText(addAddressPage.getCountryDropdown(),
				fileutil.readDataFromExcelFile("Sheet1", 1, 3));

		addAddressPage.getCityTextField().sendKeys(fileutil.readDataFromExcelFile("Sheet1", 1, 4));
		addAddressPage.getAddress1TextField().sendKeys(fileutil.readDataFromExcelFile("Sheet1", 1, 5));
		addAddressPage.getZipCodeTextField().sendKeys(fileutil.readDataFromExcelFile("Sheet1", 1, 6));
		addAddressPage.getPhoneNumberTextField().sendKeys(fileutil.readDataFromExcelFile("Sheet1", 1, 7));
		addAddressPage.getSaveBtn().click();

		Thread.sleep(3000);
		webDriverUtil.captureWebPageScreenshot(driver);

	}
}
