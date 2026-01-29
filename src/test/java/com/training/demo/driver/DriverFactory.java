package com.training.demo.driver;

import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public final class DriverFactory {
	private DriverFactory() {
	}

	private static final ThreadLocal<WebDriver> TL_DRIVER = new ThreadLocal<>();

	public static void initDriver() {
		if (TL_DRIVER.get() == null) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			WebDriver driver = new ChromeDriver(options);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.manage().window().maximize();
			TL_DRIVER.set(driver);
		}
	}

	public static WebDriver getDriver() {
		return TL_DRIVER.get();
	}

	public static void quitDriver() {
		WebDriver driver = TL_DRIVER.get();
		if (driver != null) {
			driver.quit();
			TL_DRIVER.remove();
		}
	}

	public static String getScreenshotBase64() {
		WebDriver driver = getDriver();
		if (driver == null)
			return null;
		return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
	}
}