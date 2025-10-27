package assignmentTestcases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class Assignment3 extends BaseTest{

	@Test
	public void guru99() {
		driver.get("https://demo.guru99.com/selenium/newtours/reservation.php");
		
		if(assignment.getProperty("tripType").equals("oneway")) {
			driver.findElement(By.xpath("//input[@type='radio'][@value='oneway']")).click();
		}
		
		WebElement passengerCount=driver.findElement(By.name("passCount"));
		Select passCountDD = new Select(passengerCount);
		passCountDD.selectByValue(assignment.getProperty("passengerCount"));
		driver.findElement(By.name("findFlights")).click();
		String message=driver.findElement(By.xpath("//p[@align='left']/font/b/font[1]")).getText();
		System.out.println(message);
		Assert.assertTrue(message.contains("After flight finder"),"Please check it didnot navigate to next screen");
		
	}
}
