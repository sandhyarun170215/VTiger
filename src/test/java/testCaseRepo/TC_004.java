package testCaseRepo;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewOrganizationPage;
import objectRepo.HomePage;
import objectRepo.OrganizationsPage;
@Listeners(genericUtility.ListenersImplimentation.class)
public class TC_004 extends BaseClass {
	
	@Test(groups = {"Smoke","Regression"})
	public void ORG_001() throws IOException, InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.clickOnOrganizationMenu();
		OrganizationsPage op = new OrganizationsPage(driver);
		op.clickOnCreatingNewOrganizationIcon();
		String orgName = eUtil.getSingleDataFromExcelFile("Organization", 1, 1);
		String website = eUtil.getSingleDataFromExcelFile("Organization", 1, 2);
		String phone = eUtil.getSingleDataFromExcelFile("Organization", 1, 3);
		int randnum = jUtil.generateRandom(10000);
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createNewOrganization(orgName+randnum, website, phone);
		Thread.sleep(2000);
	}

}
