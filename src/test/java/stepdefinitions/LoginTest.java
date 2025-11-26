package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.TestRunner;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest {
	
	WebDriver driver;
//	public LoginTest(WebDriver driver) {
//		this.driver=driver;
//	}
	@Given("website is loaded sucessfully")
	public void website_is_loaded_sucessfully() {
	    System.out.println("website is loading");
	    driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.saucedemo.com/");
	}
	@When("username and password typed")
	public void username_and_password_typed() {
	    System.out.println("uname and pass");
	    WebElement user=driver.findElement(By.name("user-name"));
	    user.sendKeys("standard_user");
	    WebElement password=driver.findElement(By.name("password"));
	    password.sendKeys("secret_sauce");
	}

	@And("clicks the login button")
	public void clicks_the_login_button() {
	    System.out.println("btn click");
	    WebElement btn=driver.findElement(By.id("login-button"));
	    btn.click();
	}

	@Then("home page is loaded successfully")
	public void home_page_is_loaded_successfully() {
	    System.out.println("Home page successfully loaded");

}
}
