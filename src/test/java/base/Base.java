//package base;
//
//import java.time.Duration;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.BeforeTest;
//
//public class Base {
//	
//
//	WebDriver driver;
//	@BeforeTest
//	public void setup(){
//		driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.get("https://www.saucedemo.com/");
////		WebElement load=driver.findElement(By.xpath("//div[@class='login_logo']"));
////	    load.isDisplayed();
//	}
//}