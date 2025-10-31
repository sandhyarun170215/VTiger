package testCaseRepo;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import genericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

@Listeners(genericUtility.ListenersImplimentation.class)
public class TC_002  extends BaseClass{
	
	@Test(groups = {"Regression"})
	public void LE_002() throws IOException
	{
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lep = new LeadsPage(driver);
		lep.clickOnCreateNewLeadIcon();
		String lName = eUtil.getSingleDataFromExcelFile("Leads", 4, 1);
		String company = eUtil.getSingleDataFromExcelFile("Leads", 4, 2);
		String leadSource = eUtil.getSingleDataFromExcelFile("Leads", 4, 3);
		String noOfEmployees = eUtil.getSingleDataFromExcelFile("Leads", 4, 4);
		String mobile = eUtil.getSingleDataFromExcelFile("Leads", 4, 5);
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
		cnlp.createNewLead(lName, company, leadSource, noOfEmployees, mobile);
		
	}
	// method level execution for Maven
	//@Test
	//public void hi()
	//{
	//	System.out.println("hi");
	//}
	
}
