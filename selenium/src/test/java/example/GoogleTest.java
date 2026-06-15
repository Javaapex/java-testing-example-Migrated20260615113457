package example;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import support.Browser;

public class GoogleTest {

	WebDriver driver = Browser.launch();

	@Test
	public void googleForCheese() {
		driver.get("https://www.google.com");
		WebElement element = driver.findElement(By.name("q"));
		element.sendKeys("Cheese!");

		element.submit();

		driver.findElement(By.id("res"));
		assertThat(driver.findElement(By.tagName("body")).getText(), containsString("curds"));
	}

	@AfterEach
	public void quitBrowser() {
		driver.quit();
	}
}