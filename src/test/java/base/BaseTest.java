package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import utility.ExcelReader;

public class BaseTest {

	public static WebDriver driver;
	public static Properties assignment = new Properties();
	public static FileInputStream fis;
	WebDriverWait wait;
	public ExcelReader excel = new ExcelReader("./src/test/resources/data/assignment2TestData.xlsx");
	@BeforeClass
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		try {
			fis = new FileInputStream("./src/test/resources/properties/assignments.properties");
			assignment.load(fis);
		}
		catch (IOException e) {
				System.out.println("Unable to load properties file");
			}
		}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
