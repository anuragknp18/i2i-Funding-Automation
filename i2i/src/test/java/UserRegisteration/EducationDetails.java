
package UserRegisteration;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import utilityClass.EduUtil;
import utilityClass.TestDataUtil;

public class EducationDetails {

	@Test
	public void EducationDetailsTest() throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		try {

			driver.manage().window().maximize();

			// Explicit Wait
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			driver.get("https://www.stagingi2i.com/");

			// Login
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

			// Fetch random education data
			Map<String, String> data = EduUtil.getEducationData();

			System.out.println("Selected Education Data: " + data);

			// Highest Degree - Type and Select
			EduUtil.selectTypeahead(driver, wait, By.xpath("//input[@placeholder='Search and select a degree']"),
					data.get("Degree"));

			// College Name - Type and Select
			EduUtil.selectTypeahead(driver, wait, By.xpath("//input[@placeholder='Search and select a college']"),
					data.get("College"));

			// Specialization - Type and Select
			EduUtil.selectTypeahead(driver, wait,
					By.xpath("//input[@placeholder='Search and select a specialization']"), data.get("Specialization"));

			// Graduation Year
			WebElement year = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='exampleSelect']")));

			Select selectYear = new Select(year);

			selectYear.selectByVisibleText(data.get("Year"));

			// Save button
			WebElement saveBtn = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//button[@type='submit' and .//span[normalize-space()='Save']]")));

			driver.findElement(By.xpath("//button[.//span[normalize-space()='Save']]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@class='tab-form-btn']//button[contains(text(),'Next')]")).click();
			System.out.println("Education Details Filled Successfully!");

		} finally {
			Thread.sleep(5000);
			driver.quit();
		}
	}
}
