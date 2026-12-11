
package UserRegisteration;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import utilityClass.TestDataUtil;

public class Documents {

	@Test
	public void documentDetailsTest() throws InterruptedException {

		// Chrome configuration
		ChromeOptions options = new ChromeOptions();

		// Automatically allow camera permission
		options.addArguments("--use-fake-ui-for-media-stream");

		// Launch Chrome
		WebDriver driver = new ChromeDriver(options);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		// STEP 1: Open website
		driver.get("https://www.stagingi2i.com/");

		System.out.println("Website opened");

		// STEP 2: Click Sign In
		driver.findElement(By.xpath("//a[@href='/sign-in']")).click();

		WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//label[normalize-space()='Email id']/preceding-sibling::input")));

		emailInput.sendKeys(TestDataUtil.getStoredEmail());

		WebElement passwordInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//label[normalize-space()='Password']/preceding-sibling::input")));

		passwordInput.sendKeys(TestDataUtil.getStoredPassword());

		// Login button
		WebElement loginBtn = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[@type='submit' and .//span[normalize-space()='Login']]")));

		loginBtn.click();

		// Continue button
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[text()='Continue']")).click();

		// Click on Upload

		WebElement selfieInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//app-fileinput[.//label[contains(.,'Selfie from camera live')]]//input[contains(@class,'custom-file-input')]")));

		// Click actual input using JavaScript
		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", selfieInput);

		System.out.println("Selfie input clicked");

		WebElement captureButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//button[@type='button' and contains(@class,'button_vedio') and .//span[normalize-space()='Capture Photo']]")));
		Thread.sleep(2000);

		captureButton.click();

		System.out.println("Capture Photo clicked");

		WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//button[@type='button' and contains(@class,'btn-success') and contains(@class,'button_vedio') and .//span[normalize-space()='Upload/Confirm/Save']]")));

		saveButton.click();

		System.out.println("Upload/Confirm/Save clicked");

		String basePath = System.getProperty("user.dir") + "/src/test/resources/Docs/";

		// PAN Card
		WebElement panCard = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//app-fileinput[.//label[normalize-space()='PAN Card']]//input[@type='file']")));
		panCard.sendKeys(basePath + "pancard.jpg");
		System.out.println("PAN Card uploaded");

		// Aadhar Card Front
		WebElement aadharFront = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//app-fileinput[.//label[normalize-space()='Aadhar Card']]//input[@type='file']")));
		aadharFront.sendKeys(basePath + "adhaarfront.jpg");
		System.out.println("Aadhar Front uploaded");

		// Aadhar Card Back
		WebElement aadharBack = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//app-fileinput[.//label[normalize-space()='Aadhar Card Back']]//input[@type='file']")));
		aadharBack.sendKeys(basePath + "adhaarback.jpg");
		System.out.println("Aadhar Back uploaded");

		// Current Address Proof

		WebElement addressProofDropdown = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@name='exampleSelect']")));

		Select addressProofSelect = new Select(addressProofDropdown);

		addressProofSelect.selectByVisibleText("Electricty Bill");

		System.out.println("Address Proof type selected: Electricity Bill");

		// Upload Address Proof

		String filePath = System.getProperty("user.dir") + "/src/test/resources/Docs/addressproof.png";

		WebElement addressProofBox = driver.findElement(
				By.xpath("//div[contains(@class,'form-box')][.//label[normalize-space()='Current Address Proof']]"));

		WebElement uploadInput = addressProofBox.findElement(By.xpath(".//input[@type='file']"));

		uploadInput.sendKeys(filePath);

		System.out.println("Address Proof successfully uploded");

		// Bank Account Statement
		WebElement bankStatement = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//app-fileinput[.//label[normalize-space()='Bank Account Statement (Last 12 Months)']]//input[@type='file']")));
		bankStatement.sendKeys(basePath + "bankstatement.png");
		System.out.println("Bank Statement uploaded");

		// Business PAN Card
		WebElement businessPan = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//app-fileinput[.//label[normalize-space()='Business PAN Card']]//input[@type='file']")));
		businessPan.sendKeys(basePath + "businesspan.jpg");
		System.out.println("Business PAN uploaded");

		// Company Registration Documents
		WebElement companyRegistration = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//app-fileinput[.//label[normalize-space()='Company Registration Documents']]//input[@type='file']")));
		companyRegistration.sendKeys(basePath + "comregdoc.jpg");
		System.out.println("Company Registration Document uploaded");

		// 1st Year Income Tax Return
		WebElement firstITR = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//app-fileinput[.//label[normalize-space()='Last Year Income Tax Return']]//input[@type='file']")));
		firstITR.sendKeys(basePath + "Lastyearincomereturn.jpg");
		System.out.println("1st Year ITR uploaded");

		// 2nd Year Income Tax Return
		WebElement secondITR = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//app-fileinput[.//label[normalize-space()='2nd Last Year Income Tax Return']]//input[@type='file']")));
		secondITR.sendKeys(basePath + "Lastyearincomereturn.jpg");
		System.out.println("2nd Year ITR uploaded");

		// 3rd Year Income Tax Return
		WebElement thirdITR = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//app-fileinput[.//label[normalize-space()='3rd Last Year Income Tax Return']]//input[@type='file']")));
		thirdITR.sendKeys(basePath + "Lastyearincomereturn.jpg");
		System.out.println("3rd Year ITR uploaded");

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

		System.out.println("Both authorization checkboxes selected");

		Thread.sleep(2000);

		WebElement submit = driver.findElement(By.xpath("//div[@class='tab-form-btn']//button[@type='submit']"));

		submit.click();

		System.out.println("Submit button clicked");

		Thread.sleep(3000);

		driver.findElement(By.xpath("//button[.//span[normalize-space()='Here']]")).click();

	}
}