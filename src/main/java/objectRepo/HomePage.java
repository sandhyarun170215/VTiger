package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class HomePage {
	
	@FindBy(xpath = "//td[@class='tabUnSelected']/a[text()='Leads']")
	private WebElement leadsMenu;
	
	@FindBy(xpath = "//td[@class='tabUnSelected']/a[text()='Organizations']")
	private WebElement organizationMenu;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsIcon;
	
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement logoutOption;
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}

	public WebElement getLeadsMenu() {
		return leadsMenu;
	}

	public WebElement getOrganizationMenu() {
		return organizationMenu;
	}

	public WebElement getAccountsIcon() {
		return accountsIcon;
	}

	public WebElement getLogoutOption() {
		return logoutOption;
	}
	
	/**
	 * This is a business library to click on leads menu
	 */
	public void clickOnLeadsMenu()
	{
	  getLeadsMenu().click();	
	}
	
	/**
	 * This is a business library to click on organization menu
	 */
	public void clickOnOrganizationMenu()
	{
		getOrganizationMenu().click();
	}
	
	/**
	 * This is a business library to perform logout operation
	 * @throws InterruptedException 
	 */
	public void signOutOperation(WebDriver driver) throws InterruptedException
	{
		SeleniumUtility sUtil = new SeleniumUtility();
		sUtil.mouseHoveringAction(driver, getAccountsIcon());
		Thread.sleep(2000);
		getLogoutOption().click();
	}
}
