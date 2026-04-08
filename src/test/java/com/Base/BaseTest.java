package com.Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeOptions;
import java.net.URL;
import java.time.Duration;

import org.testng.annotations.Parameters;




public class BaseTest {
	 protected WebDriver driver;

	    @Parameters("browser")
	    @BeforeMethod
	    public void setup(String browser) throws Exception {

	        if (browser.equalsIgnoreCase("chrome")) {
	        	  ChromeOptions options = new ChromeOptions();
	              options.addArguments("--no-sandbox");
	              options.addArguments("--disable-dev-shm-usage");
	              options.addArguments("--disable-gpu");
	              options.addArguments("--remote-allow-origins=*");
	              options.addArguments("--disable-extensions");
	              options.addArguments("--disable-notifications");

	              driver = new RemoteWebDriver(
	                      new URL("http://localhost:4444"),
	                      options
	              );

	          } else if (browser.equalsIgnoreCase("firefox")) {

	              FirefoxOptions options = new FirefoxOptions();

	              driver = new RemoteWebDriver(
	                      new URL("http://localhost:4444"),
	                      options
	              );

	          } else if (browser.equalsIgnoreCase("edge")) {

	              EdgeOptions options = new EdgeOptions();
	              options.addArguments("--no-sandbox");
	              options.addArguments("--disable-dev-shm-usage");
	              options.addArguments("--disable-gpu");
	              options.addArguments("--remote-allow-origins=*");
	              options.addArguments("--disable-extensions");
	              options.addArguments("--disable-notifications");

	              driver = new RemoteWebDriver(
	                      new URL("http://localhost:4444"),
	                      options
	              );
	          }

	          driver.manage().window().maximize();
	          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	      }
	    @org.testng.annotations.AfterMethod
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	    }


