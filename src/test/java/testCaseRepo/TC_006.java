package testCaseRepo;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewOrganizationPage;
import objectRepo.HomePage;
import objectRepo.OrganizationsPage;
@Listeners(genericUtility.ListenersImplimentation.class)
public class TC_006 extends BaseClass{
	
	@Test(groups = {"Regression"})
	public void ORG_003() throws IOException, InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.clickOnOrganizationMenu();
		OrganizationsPage op = new OrganizationsPage(driver);
		op.clickOnCreatingNewOrganizationIcon();
		String orgName = eUtil.getSingleDataFromExcelFile("Organization", 7, 1);
		String email = eUtil.getSingleDataFromExcelFile("Organization", 7, 2);
		String industry = eUtil.getSingleDataFromExcelFile("Organization", 7, 3);
		String ownerShip = eUtil.getSingleDataFromExcelFile("Organization", 7, 4);
		String billingCity = eUtil.getSingleDataFromExcelFile("Organization", 7, 5);
		String billingState = eUtil.getSingleDataFromExcelFile("Organization", 7, 6);
		String billingCountry = eUtil.getSingleDataFromExcelFile("Organization", 7, 7);
		int randNum = jUtil.generateRandom(20000);
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createNewOrganization(orgName+randNum, email, industry, ownerShip, billingCity, billingCountry, billingState);
		Thread.sleep(1000);
	}

}
 