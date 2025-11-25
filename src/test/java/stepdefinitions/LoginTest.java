package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.TestRunner;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest {

	@Given("website is loaded sucessfully")
	public void website_is_loaded_sucessfully() {
	    System.out.println("website is loading");
	}
	@When("username and password typed")
	public void username_and_password_typed() {
	    System.out.println("uname and pass");
	}

	@And("clicks the login button")
	public void clicks_the_login_button() {
	    System.out.println("btn click");
	}

	@Then("home page is loaded successfully")
	public void home_page_is_loaded_successfully() {
	    System.out.println("Home page successfully loaded");

}
}
