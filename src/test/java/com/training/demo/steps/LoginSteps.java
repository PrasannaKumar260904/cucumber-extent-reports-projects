package com.training.demo.steps;

import org.testng.Assert;

import com.training.demo.driver.DriverFactory;
import com.training.demo.pages.LoginPage;
import com.training.demo.reports.ExtentLogger;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	private LoginPage loginPage;

	@Given("I open the login page")

	public void i_open_the_login_page() {

		ExtentLogger.info("Opening login page");

		loginPage = new LoginPage(DriverFactory.getDriver());

		loginPage.open();

	}

	@When("I login with username {string} and password {string}")

	public void i_login_with_username_and_password(String user, String pass) {

		ExtentLogger.info("Logging in with user: " + user);

		loginPage.login(user, pass);

	}

	@Then("I should see message containing {string}")

	public void i_should_see_message_containing(String expected) {

		String actual = loginPage.getFlashMessage();

		ExtentLogger.info("Actual flash message: " + actual);

		Assert.assertTrue(actual.contains(expected),

				"Flash message mismatch! Expected to contain: [" + expected + "] but was: [" + actual + "]");

	}

	@Then("I should be on url containing {string}")

	public void i_should_be_on_url_containing(String partialUrl) {

		String url = loginPage.getCurrentUrl();

		ExtentLogger.info("Current URL: " + url);

		Assert.assertTrue(url.contains(partialUrl),"URL mismatch! Expected URL to contain: ["+partialUrl+"] but was:["+url+"]");

	}
	

}
