package com.training.demo.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver driver;

	// Locators for the login page elements

	private final By username = By.id("username");

	private final By password = By.id("password");

	private final By loginBtn = By.cssSelector("button[type='submit']");

	private final By flashMsg = By.id("flash");

	// Constructor to initialize the WebDriver

	public LoginPage(WebDriver driver) {

		this.driver = driver;

	}

	// Navigates to the login page URL

	public void open() {

		driver.get("https://the-internet.herokuapp.com/login");

	}

	// Performs the login action

	public void login(String user, String pass) {

		driver.findElement(username).clear();

		driver.findElement(username).sendKeys(user);

		driver.findElement(password).clear();

		driver.findElement(password).sendKeys(pass);

		driver.findElement(loginBtn).click();

	}

	// Retrieves the text from the flash notification message

	public String getFlashMessage() {

		return driver.findElement(flashMsg).getText().trim();

	}

	// Retrieves the current URL of the page

	public String getCurrentUrl() {

		return driver.getCurrentUrl();

	}

}
