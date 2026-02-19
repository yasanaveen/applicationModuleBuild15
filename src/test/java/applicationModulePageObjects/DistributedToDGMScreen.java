package applicationModulePageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;
import applicationModuleBuild15Testcases.BaseClass;

public class DistributedToDGMScreen extends BaseClass {

	private WebDriver driver;
	private WaitUtill waitUtill;

	public DistributedToDGMScreen(WebDriver driver) {
		this.driver = driver;
		this.waitUtill = new WaitUtill(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[text()='Application']")
	WebElement applicationModuleOption;

	@FindBy(xpath = "//*[text()=' Application Module']")
	WebElement applicationModuleHeadertxt;

	@FindBy(xpath = "//*[text()='Distribute Applications']")
	WebElement distributeApplicationsHeader;

	@FindBy(xpath = "//*[text()='Distribute']")
	WebElement clkdistributeTab;

	@FindBy(xpath = "//*[contains(@name,'academicYear')]")
	WebElement acdemicyearDropdown;

	@FindBy(xpath = "//*[contains(@id,'option-0')]")
	WebElement selectAcademicYearOption;

	@FindBy(xpath = "//*[contains(@name,'campusName')]")
	WebElement branchNameDropdown;

	@FindBy(xpath = "//*[contains(@class,'__YFu-J')]//li[2]")
	WebElement selectBranchNameOption;

	@FindBy(xpath = "//*[contains(@name,'issuedTo')]")
	WebElement issuedToDropdown;

	@FindBy(xpath = "//*[text()='Pavan Vizag']")
	WebElement selectIssuedToOption;

	@FindBy(xpath = "//*[contains(@name,'applicationFee')]")
	WebElement applicationFeeInputField;

	@FindBy(xpath = "//*[contains(@id,'option-1')]")
	WebElement selectApplicationFeeOption;

	@FindBy(xpath = "//*[contains(@name,'applicationSeries')]")
	WebElement applicationSeriesDropdown;

	@FindBy(xpath = "//*[contains(@id,'option-0')]")
	WebElement selectApplicationSeriesOption;

	@FindBy(xpath = "//*[contains(@id,'applicationCount')]")
	WebElement applicationCountInputField;

	@FindBy(xpath = "//*[contains(@id,'availableAppNoFrom')]")
	WebElement availableAppNoFromField;
	@FindBy(xpath = "//*[contains(@id,'availableAppNoTo')]")
	WebElement availableAppNoToField;
	
	@FindBy(xpath = "//*[contains(@id,'range')]")
	WebElement rangeInputField;
	
	@FindBy(xpath = "//*[contains(@id,'currentDateInput')]")
	WebElement currentDateInputField;
	
	@FindBy(xpath = "//*[contains(@id,'mobileNumber')]")
	WebElement getMobilenumber;
	
	@FindBy(xpath = "//*[contains(@type,'submit')]")
	WebElement insertBtn;
  
	@FindBy(xpath = "//*[contains(@type,'button')]")
	WebElement popupnoBtn;
	
	
	public void selectAcademicYear(String academicYear) {
		acdemicyearDropdown.click();
		selectAcademicYearOption.click();

	}

	public void clkApplicationModule() {
		applicationModuleOption.click();
	}

	public String applicationModuleHeadertxt() {
		return applicationModuleHeadertxt.getText();
	}

	public void clkDistributeTab() {
		clkdistributeTab.click();
	}

	public void clkBranchNameDropdown(String branchName) {
		waitUtill.waitForClickable(branchNameDropdown).click();
		waitUtill.waitForClickable(selectBranchNameOption).click();
	}

	public void clkIssuedToDropdown(String issuedTo) {
		waitUtill.waitForClickable(issuedToDropdown).click();
		waitUtill.waitForClickable(selectIssuedToOption).click();
	}

	public void clkApplicationFeeDropdown(String applicationFee) {
		applicationFeeInputField.click();
		selectApplicationFeeOption.click();
	}

	public void clkApplicationSeriesDropdown() {
		applicationSeriesDropdown.click();
		selectApplicationSeriesOption.click();
	}

	public String getApplicationCount() {
		return applicationCountInputField.getAttribute("value").trim();
	}

	public List<String> availableAppNoFromAndTo() {
		String from = availableAppNoFromField.getAttribute("value").trim();
		String to = availableAppNoToField.getAttribute("value").trim();
		return List.of(from, to);
	}
	
	public void enterRange(String range) {
		rangeInputField.sendKeys(range);
	}
	
	public void getCurrentDateFieldValue() {
		System.out.println("Current Date Field Value: " + currentDateInputField.getAttribute("value").trim());
	}
	
	public String getMobilenumber() {
		return getMobilenumber.getAttribute("value").trim();
	}
	
	public void clickInsertButton() throws InterruptedException {
		insertBtn.click();
		Thread.sleep(2000);
		popupnoBtn.click();
	}
	
	
	
	
	
	

}
