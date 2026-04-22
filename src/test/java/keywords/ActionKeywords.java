package keywords;

import org.openqa.selenium.WebElement;

import Base.BaseTest;

public class ActionKeywords {

	public static void click(WebElement element) {
		element.click();
	}

	public static void type(WebElement element, String value) {
		element.sendKeys(value);
	}

}
