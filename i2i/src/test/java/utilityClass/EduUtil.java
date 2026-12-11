
package utilityClass;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EduUtil {

    private static final Random random = new Random();

    // Static test data
    private static final String[] degrees = {
        "BCA", "MCA", "M.Tech",
        "MBBS", "MCM"
    };

    private static final String[] colleges = {
        "IOI Patna",
        "IOI Noida",
        "Potsdam Campus",
        "IOI Bangalore",
        "Institute of Management Studies",
        "Institute of Technology and Science",
        "Accurate Institute of Management & Technology",
        "FOSTIIMA Business School",
        "Glasgow Caledonian University",
        "The University of Gloucestershire",
        "Indian Institute of Management",
        "Birmingham City University",
        "Stevens Institute of Technology",
    };

    private static final String[] specializations = {
        "Software Development",
        "Web Development"
    };

    private static final String[] years = {
        "2026", "2025", "2024", "2023", "2022",
        "2021", "2020", "2019", "2018", "2017"
    };

    // Return random education data
    public static Map<String, String> getEducationData() {

        Map<String, String> data = new HashMap<>();

        data.put("Degree", degrees[random.nextInt(degrees.length)]);
        data.put("College", colleges[random.nextInt(colleges.length)]);
        data.put("Specialization", specializations[random.nextInt(specializations.length)]);
        data.put("Year", years[random.nextInt(years.length)]);

        return data;
    }

    // Select option from Angular Typeahead dropdown
    public static void selectTypeahead(
            WebDriver driver,
            WebDriverWait wait,
            By inputLocator,
            String value) {

        WebElement input = wait.until(
            ExpectedConditions.elementToBeClickable(inputLocator)
        );

        input.clear();
        input.sendKeys(value);

        String optionXpath =
            "//ngb-typeahead-window//button[@role='option' and normalize-space(.)='"
            + value + "']";

        WebElement option = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath(optionXpath)
            )
        );

        option.click();
    }
}
