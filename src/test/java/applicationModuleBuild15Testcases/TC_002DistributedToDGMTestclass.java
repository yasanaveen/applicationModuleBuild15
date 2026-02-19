package applicationModuleBuild15Testcases;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import applicationModulePageObjects.DistributedToDGMScreen;
import applicationModulePageObjects.LoginPageObjects;

public class TC_002DistributedToDGMTestclass extends BaseClass {

	@Test
	public void DistributedToDGMTest() throws InterruptedException {

		LoginPageObjects lp = new LoginPageObjects(driver);
		lp.setuserNameAndPassword("rohithghosh@email.com", "604a49d8f44cd6de4d263820d1fd8685");
		log.info("Entered username and password");
		log.info("Clicking on login button");
		// lp.logout();
		log.info("Logged out successfully");

		DistributedToDGMScreen dgm = new DistributedToDGMScreen(driver);
		dgm.clkApplicationModule();
		log.info("Clicked on Application Module");
		String headerText = dgm.applicationModuleHeadertxt();
		log.info("Application Module header text: " + headerText);
		Assert.assertEquals(headerText, "Application Module", "Application Module header text is not matching");
		log.info("Application Module header text is matching");
		dgm.clkDistributeTab();
		log.info("Clicked on Distribute Tab");

		dgm.selectAcademicYear("2026-27");
		log.info("Selected Academic Year: 2026-27");

		dgm.clkBranchNameDropdown("LANDMARK MEDICAL ACADEMY HYD");
		log.info("Clicked on Branch Name Dropdown and selected option: VASUDHA BHAVAN MADINAGUDA DAYS");
		dgm.clkIssuedToDropdown("Pavan Vizag");
		log.info("Clicked on Issued To Dropdown and selected option: Pavan Vizag");

		dgm.clkApplicationFeeDropdown("2000");
		log.info("Clicked on Application Fee Dropdown and selected option: 2000");

		dgm.clkApplicationSeriesDropdown();
		log.info("Clicked on Application Series Dropdown and selected application series option");

		// System.out.println(dgm.getApplicationCount());
		log.info("Application Count: " + dgm.getApplicationCount());

		List<String> fromAndto = dgm.availableAppNoFromAndTo();
		log.info("Available Application Numbers From: " + fromAndto.get(0));
		log.info("Available Application Numbers To: " + fromAndto.get(1));

		dgm.enterRange("1");
		log.info("Entered range: 1");

		dgm.getCurrentDateFieldValue();

		String actual = dgm.getMobilenumber();
		log.info("Mobile number field value: " + actual);
		Assert.assertEquals(actual, "90000000052", "Mobile number field value is not matching");
		
		dgm.clickInsertButton();
		log.info("Clicked on Insert button or no Btn");

	}

}
