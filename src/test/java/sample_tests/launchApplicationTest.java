package sample_tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class launchApplicationTest {
	@Test
public void VerifyApplicationOpen(){
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	driver.get("http://amazon.com");
	Assert.assertTrue(driver.findElement(By.xpath("//a[@id='nav-logo-sprites']")).isDisplayed());
	}
}
