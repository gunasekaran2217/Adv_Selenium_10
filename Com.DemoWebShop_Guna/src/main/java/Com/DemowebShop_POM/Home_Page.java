package Com.DemowebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_Page {
	public Home_Page(WebDriver driver) {
		PageFactory.initElements(driver,this);
		}
	@FindBy(partialLinkText = "Log out")
	private WebElement logoutBtn;
	
	@FindBy(partialLinkText = "Addresses")
	private WebElement addressesBtn;
	
	@FindBy(id = "small-searchterms")
	private WebElement searchTextField;
	
	@FindBy(xpath = "//input[@value='Search']")
	private WebElement searchBtn;

	public WebElement getSearchTextField() {
		return searchTextField;
	}

	public WebElement getSearchBtn() {
		return searchBtn;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public WebElement getAddressesBtn() {
		return addressesBtn;
	}
	

}
