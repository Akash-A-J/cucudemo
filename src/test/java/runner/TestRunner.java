package runner;
//import java.time.Duration;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

//import io.cucumber.core.internal.com.fasterxml.jackson.databind.deser.Deserializers.Base;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import stepdefinitions.LoginTest;
@CucumberOptions(
		features="src/test/resources/features",
		glue="stepdefinitions",
		plugin={"pretty","html:target/cucu.html"}
		)

public class TestRunner extends AbstractTestNGCucumberTests{
//	LoginTest obj;
//	WebDriver driver;
//	public void log(){
//		obj=new LoginTest(driver);
//	}
//	@BeforeTest
//	public static void main(String[] args){
//		driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.get("https://www.saucedemo.com/");
//		WebElement load=driver.findElement(By.xpath("//div[@class='login_logo']"));
//	    load.isDisplayed();
//	}

	
}
