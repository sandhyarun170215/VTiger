package testCaseRepo;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

@Listeners(genericUtility.ListenersImplimentation.class)
public class TC_001 extends BaseClass {
	
	int i=0;
	
	@Test(groups = {"Smoke","Sanity"},retryAnalyzer = genericUtility.RetryAnalyzerImplementation.class)
	
	public void LE_001() throws IOException
	{
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lep = new LeadsPage(driver);
		lep.clickOnCreateNewLeadIcon();
		i++;
		if(i<=3)
		  Assert.fail();
		String fName = eUtil.getSingleDataFromExcelFile("Leads", 1, 1);
		String lName = eUtil.getSingleDataFromExcelFile("Leads", 1, 2);
		String company = eUtil.getSingleDataFromExcelFile("Leads", 1, 3);
		CreatingNewLeadPage  cnlp = new CreatingNewLeadPage(driver);
		cnlp.createNewLead(fName, lName, company); 
	}

}
