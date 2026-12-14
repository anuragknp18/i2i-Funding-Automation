package FullLoanRegistrationFlow;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import utilityClass.EduUtil;
import utilityClass.EmploymentUtil;
import utilityClass.PersonalDetailsUtil;
import utilityClass.TestDataUtil;

public class FullLoanRegisterFlow {
	public String getOtp(WebDriverWait wait, String labelText) {
		String xpath = "//label[normalize-space()='" + labelText + "']/ancestor::div[contains(@class,'form-box')][1]";

		return wait.until(d -> {
			List<WebElement> feedback = d
					.findElements(By.xpath(xpath + "//*[contains(@class,'form-control-feedback')]"));
			if (feedback.size() >= 2) {
				String otp = feedback.get(1).getText().trim();
				if (otp.matches("\\d{6}")) {
					return otp;
				}
			}
			return null;
		});
	}

	public void selectCheckbox(WebDriver driver, WebDriverWait wait, String description) {

		String xpath = "//label[contains(@class,'custom-checkbox')]"
				+ "[.//span[contains(@class,'custom-control-description') " + "and contains(.,'" + description + "')]]";

		WebElement label = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));

		WebElement checkbox = label.findElement(By.cssSelector("input[type='checkbox']"));

		if (!checkbox.isSelected()) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
		}

		wait.until(d -> checkbox.isSelected());
	}

	@Test
	public void userRegistration() throws InterruptedException, IOException {

		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.media_stream_camera", 1);
		options.setExperimentalOption("prefs", prefs);
		options.addArguments("--use-fake-ui-for-media-stream");

		WebDriver driver = new ChromeDriver(options);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		driver.manage().window().maximize();

		driver.get("https://www.stagingi2i.com/");

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/user/signup']"))).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[normalize-space()='For Personal Loan']")))
				.click();

		TestDataUtil data = new TestDataUtil();

		String firstName = data.getFirstName();
		String middleName = data.getMiddleName();
		String lastName = data.getLastName();
		String aadhaar = data.getAadhaar();
		String pan = data.getPAN();
		String email = data.getEmail();
		String mobile = data.getMobile();
		String password = data.getPassword();
		List<WebElement> fields = wait.until(

				ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("input[appi2iinput][type='text']")));

		fields.get(0).sendKeys(firstName);

		fields.get(1).sendKeys(middleName);

		fields.get(2).sendKeys(lastName);

		driver.findElement(By.xpath("//label[.//input[@id='radio1']]")).click();

		fields.get(3).sendKeys(aadhaar);

		fields.get(4).sendKeys(pan);

		fields.get(5).sendKeys(email);

		List<WebElement> passwordFields = wait.until(ExpectedConditions
				.presenceOfAllElementsLocatedBy(By.cssSelector("input[appi2iinput][type='password']")));

		passwordFields.get(0).sendKeys(password);

		passwordFields.get(1).sendKeys(password);

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[ng2telinput][type='tel']")))
				.sendKeys(mobile);

		Thread.sleep(8000);

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[normalize-space()='Send OTP']]")))
				.click();

		Thread.sleep(5000);

		String emailOtp = getOtp(wait, "Enter Email OTP");

		String mobileOtp = getOtp(wait, "Enter Mobile OTP");

		String emailXpath = "//label[normalize-space()='Enter Email OTP']"
				+ "/ancestor::div[contains(@class,'form-box')][1]";

		String mobileXpath = "//label[normalize-space()='Enter Mobile OTP']"
				+ "/ancestor::div[contains(@class,'form-box')][1]";

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(emailXpath + "//input[@appi2iinput]")))
				.sendKeys(emailOtp);

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(mobileXpath + "//input[@appi2iinput]")))
				.sendKeys(mobileOtp);

		Thread.sleep(6000);

		selectCheckbox(driver, wait, "I have read, understood");

		selectCheckbox(driver, wait, "I agree to i2ifunding.com requesting");

		Thread.sleep(1000);

		By submitLocator = By.xpath("//div[contains(@class,'tab-form-btn')]"
				+ "//button[@type='submit' and .//span[normalize-space()='Submit']]");

		WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(submitLocator));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", submitButton);
		submitButton.click();

		Thread.sleep(2000);

		int loanAmount = java.util.concurrent.ThreadLocalRandom.current().nextInt(500, 50001);
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[appi2inumberinput][type='number']"))
				.sendKeys(String.valueOf(loanAmount));

		Select tenure = new Select(driver.findElement(By.xpath("//select[.//option[normalize-space()='1 Months']]")));

		tenure.selectByVisibleText("6 Months");

		Select purpose = new Select(
				driver.findElement(By.xpath("//select[.//option[normalize-space()='Personal Loan']]")));

		purpose.selectByVisibleText("Personal Loan");

		driver.findElement(By.xpath("//label[contains(@class,'custom-radio') and .//span[normalize-space()='Single']]"))
				.click();

		WebElement calendar = driver.findElement(
			    By.cssSelector("button[aria-label='Open Calendar']")
			);

			((JavascriptExecutor) driver).executeScript(
			    "arguments[0].scrollIntoView({block:'center'});",
			    calendar
			);

			Thread.sleep(1000);

			((JavascriptExecutor) driver).executeScript(
			    "arguments[0].click();",
			    calendar
			);

		driver.findElement(By.xpath("//button[@class='headerlabelbtn yearlabel' and text()='2026']")).click();

		driver.findElement(
				By.xpath("//td[@class='yearchangebtncell' and @colspan='5']/button[contains(@class,'mydpup')]"))
				.click();

		driver.findElement(By.xpath("//div[@class='yearvalue' and text()='2004']")).click();

		driver.findElement(By.xpath(
				"//div[contains(@class,'datevalue') and contains(@class,'currmonth')]/span[normalize-space()='31']"))
				.click();

		WebElement pinCode = driver
				.findElement(By.xpath("//label[contains(normalize-space(),'Residence Pin')]/preceding-sibling::input"));

		pinCode.sendKeys("201301");

		pinCode.sendKeys(Keys.TAB);

		driver.findElement(By.xpath("//label[normalize-space()='City']/preceding-sibling::input")).click();

		driver.findElement(By.xpath("//select[@name='empSelect']")).sendKeys("Business");

		driver.findElement(By.xpath("//label[text()='Business Establishment Year']/preceding-sibling::input"))
				.sendKeys("2020");

		driver.findElement(By.xpath("//label[text()='Business Type']/preceding-sibling::input")).sendKeys("Retail");

		driver.findElement(By.xpath("//label[text()='Gross Annual Turnover (In Rs.)']/preceding-sibling::input"))
				.sendKeys("500000");

		driver.findElement(By.xpath("//label[text()='Gross Annual Profit (In Rs.)']/preceding-sibling::input"))
				.sendKeys("100000");

		new Select(driver.findElement(By.xpath("//label[text()='Residence Type']/preceding-sibling::select")))
				.selectByVisibleText("Own");

		driver.findElement(By.xpath("//label[text()='Any Other Monthly Income (in Rs.)']/preceding-sibling::input"))
				.sendKeys("10000");

		driver.findElement(By.xpath("//input[@id='noLoan']/following-sibling::span[text()='No']")).click();

		driver.findElement(By.xpath("//input[@id='noCredit']/following-sibling::span[text()='No']")).click();

		driver.findElement(By.xpath("//input[@id='noSettlementin24Months']/following-sibling::span[text()='No']"))
				.click();

		driver.findElement(By.xpath("//input[@id='noUnpaidEMIin3Months']/following-sibling::span[text()='No']"))
				.click();

		driver.findElement(By.xpath("//label[text()='CIBIL Score (Credit Bureau Score)']/preceding-sibling::input"))
				.sendKeys("750");

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[@class='btn i2ibtn-orange' and .//span[text()='Next']]")).click();

		Thread.sleep(1000);

		WebElement firstNameInput = wait.until(

				ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='First Name']")));

		firstNameInput.sendKeys(PersonalDetailsUtil.getRandomFirstName());

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Middle Name']")))
				.sendKeys(PersonalDetailsUtil.getRandomMiddleName());

		driver.findElement(By.xpath("//input[@placeholder='Last Name']"))
				.sendKeys(PersonalDetailsUtil.getRandomLastName());

		WebElement addressInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//app-addressinput//div[contains(@class,'form-box')][.//label[normalize-space()='Address']]//input")));

		addressInput.sendKeys(PersonalDetailsUtil.getRandomAddress());

		driver.findElement(By.xpath("//label[normalize-space()='Pincode']/preceding-sibling::input"))
				.sendKeys(PersonalDetailsUtil.getRandomPincode());

		WebElement checkboxLabel = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//span[normalize-space()='Current Address if same as Permanent Address']")));

		checkboxLabel.click();

		Thread.sleep(1000);

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[@type='submit' and .//span[normalize-space()='Save']]")))
				.click();

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[@type='submit' and normalize-space()='Next']"))).click();

		Thread.sleep(1000);

		Map<String, String> data1 = EmploymentUtil.getNextRecord();

		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//label[normalize-space()='Business Name']/preceding-sibling::input")))
				.sendKeys(data1.get("BusinessName"));

		driver.findElement(By.xpath("//label[contains(.,'Business Website')]/preceding-sibling::input"))
				.sendKeys(data1.get("Website"));

		driver.findElement(By.xpath("//label[contains(.,'TAN Number')]/preceding-sibling::input"))
				.sendKeys(data1.get("TAN"));

		driver.findElement(By.xpath("//email-fileinput//label[normalize-space()='Email-Id']/preceding-sibling::input"))
				.sendKeys(data1.get("Email"));

		driver.findElement(By.xpath("//pan-fileinput//label[normalize-space()='Pan Number']/preceding-sibling::input"))
				.sendKeys(data1.get("PAN"));

		driver.findElement(By.xpath("//app-addressinput//label[normalize-space()='Address']/preceding-sibling::input"))
				.sendKeys(data1.get("Address"));

		WebElement officePincode = driver.findElement(
				By.xpath("//app-addressinput//label[normalize-space()='Pincode']/preceding-sibling::input"));

		officePincode.sendKeys(data1.get("Pincode"));

		officePincode.sendKeys(Keys.TAB);

		driver.findElement(By.xpath("//input[@placeholder='STD Code']")).sendKeys(data1.get("STDCode"));

		driver.findElement(By.xpath("//input[@placeholder='Phone No.']")).sendKeys(data1.get("PhoneNo"));

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[@type='submit' and .//span[normalize-space()='Save']]")))
				.click();

		int rowNumber = Integer.parseInt(data1.get("ExcelRow"));

		EmploymentUtil.updateStatus(rowNumber, "USED");

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[@type='submit' and normalize-space()='Next']"))).click();

		Thread.sleep(2000);

		Map<String, String> data2 = EduUtil.getEducationData();

		EduUtil.selectTypeahead(driver, wait, By.xpath("//input[@placeholder='Search and select a degree']"),
				data2.get("Degree"));

		EduUtil.selectTypeahead(driver, wait, By.xpath("//input[@placeholder='Search and select a college']"),
				data2.get("College"));

		EduUtil.selectTypeahead(driver, wait, By.xpath("//input[@placeholder='Search and select a specialization']"),
				data2.get("Specialization"));

		new Select(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='exampleSelect']"))))
				.selectByVisibleText(data2.get("Year"));

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[@type='submit' and .//span[normalize-space()='Save']]")))
				.click();

		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[contains(@class,'tab-form-btn')]//button[contains(normalize-space(),'Next')]")))
				.click();

		Thread.sleep(2000);

		WebElement selfieInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//app-fileinput[.//label[contains(.,'Selfie from camera live')]]//input[contains(@class,'custom-file-input')]")));

		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", selfieInput);
		Thread.sleep(3000);
		WebElement captureButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//button[@type='button' and contains(@class,'button_vedio') and .//span[normalize-space()='Capture Photo']]")));

		Thread.sleep(2000);

		captureButton.click();
		WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//button[@type='button' and contains(@class,'btn-success') and contains(@class,'button_vedio') and .//span[normalize-space()='Upload/Confirm/Save']]")));

		saveButton.click();
		String basePath = System.getProperty("user.dir") + "/src/test/resources/Docs/";

		WebElement panCard = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//app-fileinput[.//label[normalize-space()='PAN Card']]//input[@type='file']"))

		);

		panCard.sendKeys(basePath + "pancard.jpg");
		WebElement aadharFront = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//app-fileinput[.//label[normalize-space()='Aadhar Card']]//input[@type='file']")));

		aadharFront.sendKeys(basePath + "adhaarfront.jpg");
		WebElement aadharBack = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//app-fileinput[.//label[normalize-space()='Aadhar Card Back']]//input[@type='file']")));

		aadharBack.sendKeys(basePath + "adhaarback.jpg");
		WebElement addressProofDropdown = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@name='exampleSelect']")));

		Select addressProofSelect = new Select(addressProofDropdown);

		addressProofSelect.selectByVisibleText("Electricty Bill");
		String filePath = System.getProperty("user.dir") + "/src/test/resources/Docs/addressproof.png";

		WebElement addressProofBox = driver.findElement(
				By.xpath("//div[contains(@class,'form-box')][.//label[normalize-space()='Current Address Proof']]"));

		WebElement uploadInput = addressProofBox.findElement(By.xpath(".//input[@type='file']"));

		uploadInput.sendKeys(filePath);
		WebElement bankStatement = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//app-fileinput[.//label[normalize-space()='Bank Account Statement (Last 12 Months)']]//input[@type='file']")));

		bankStatement.sendKeys(basePath + "bankstatement.png");
		WebElement businessPan = wait.until(

				ExpectedConditions.presenceOfElementLocated(By.xpath(
						"//app-fileinput[.//label[normalize-space()='Business PAN Card']]//input[@type='file']")));

		businessPan.sendKeys(basePath + "businesspan.jpg");
		WebElement companyRegistration = wait.until(

				ExpectedConditions.presenceOfElementLocated(By.xpath(
						"//app-fileinput[.//label[normalize-space()='Company Registration Documents']]//input[@type='file']"))

		);

		companyRegistration.sendKeys(basePath + "comregdoc.jpg");
		WebElement firstITR = wait.until(

				ExpectedConditions.presenceOfElementLocated(By.xpath(
						"//app-fileinput[.//label[normalize-space()='Last Year Income Tax Return']]//input[@type='file']")));

		firstITR.sendKeys(basePath + "Lastyearincomereturn.jpg");

		WebElement secondITR = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//app-fileinput[.//label[normalize-space()='2nd Last Year Income Tax Return']]//input[@type='file']")));

		secondITR.sendKeys(basePath + "Lastyearincomereturn.jpg");

		WebElement thirdITR = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//app-fileinput[.//label[normalize-space()='3rd Last Year Income Tax Return']]//input[@type='file']")));

		thirdITR.sendKeys(basePath + "Lastyearincomereturn.jpg");

		WebElement checkbox1 = driver.findElement(
				By.xpath("(//div[@class='form-box-full']//label[@class='custom-control custom-checkbox'])[1]"));

		if (!checkbox1.findElement(By.tagName("input")).isSelected()) {
			checkbox1.click();
		}

		WebElement checkbox2 = driver.findElement(
				By.xpath("(//div[@class='form-box-full']//label[@class='custom-control custom-checkbox'])[2]"));

		if (!checkbox2.findElement(By.tagName("input")).isSelected()) {
			checkbox2.click();
		}

		Thread.sleep(2000);

		WebElement submit = driver.findElement(By.xpath("//div[@class='tab-form-btn']//button[@type='submit']"));

		submit.click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[.//span[normalize-space()='Here']]")).click();
	}
}
