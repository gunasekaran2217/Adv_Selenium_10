package Com.DemowebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Book_Page {
	public Book_Page(WebDriver driver) {
		PageFactory.initElements(driver,this);
	 }
	@FindBy(xpath = "//input[@value='Add to cart']")
	private WebElement addToCartBtn;
	
	@FindBy(partialLinkText = "Shopping cart")
	private WebElement shoppingCartBtn;

	public WebElement getAddToCartBtn() {
		return addToCartBtn;
	}

	public WebElement getShoppingCartBtn() {
		return shoppingCartBtn;
	}

}
