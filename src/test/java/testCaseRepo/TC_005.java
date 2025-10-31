package testCaseRepo;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewOrganizationPage;
import objectRepo.HomePage;
import objectRepo.OrganizationsPage;
@Listeners(genericUtility.ListenersImplimentation.class)
public class TC_005 extends BaseClass {
	
	@Test(groups = {"Sanity"})
	public void ORG_002() throws IOException, InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.clickOnOrganizationMenu();
		OrganizationsPage op = new OrganizationsPage(driver);
		op.clickOnCreatingNewOrganizationIcon();
		String orgName = eUtil.getSingleDataFromExcelFile("Organization", 4, 1);
		String email = eUtil.getSingleDataFromExcelFile("Organization", 4, 2);
		String industry = eUtil.getSingleDataFromExcelFile("Organization", 4, 3);
		String ownerShip = eUtil.getSingleDataFromExcelFile("Organization", 4, 4);
		int randNum = jUtil.generateRandom(10000);
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createNewOrganization(orgName+randNum, email, industry, ownerShip);
		Thread.sleep(1000);
	}

}
