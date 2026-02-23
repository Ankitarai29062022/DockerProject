package Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class base {
    protected static WebDriver driver;

    public static void setUp(String OS, String browser) throws MalformedURLException, InterruptedException {
        try {
            // Load config file
            Properties config = new Properties();
            FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/config.properties");
            config.load(fis);

            String executionEnv = config.getProperty("execution_env");
            String gridUrl = config.getProperty("grid_url");
            URL hubUrl = new URL(gridUrl);

            if ("remote".equalsIgnoreCase(executionEnv)) {
                switch (browser.toLowerCase()) {
                    case "chrome":
                        ChromeOptions chromeOptions = new ChromeOptions();
                        chromeOptions.addArguments("--headless", "--disable-gpu", "--no-sandbox");
                        // Remove platformName or set to linux
                        driver = new RemoteWebDriver(hubUrl, chromeOptions);
                        break;

                    case "firefox":
                        FirefoxOptions firefoxOptions = new FirefoxOptions();
                        firefoxOptions.addArguments("--headless");
                        driver = new RemoteWebDriver(hubUrl, firefoxOptions);
                        break;

                    case "edge":
                        EdgeOptions edgeOptions = new EdgeOptions();
                        edgeOptions.addArguments("--headless");
                        driver = new RemoteWebDriver(hubUrl, edgeOptions);
                        break;

                    default:
                        throw new IllegalArgumentException("Invalid remote browser: " + browser);
                }
            } else {
				switch (browser.toLowerCase()) {
					case "chrome":
						driver = new ChromeDriver();
						break;

					case "firefox":
						driver = new FirefoxDriver();
						break;

					case "edge":
						driver = new EdgeDriver();
						break;

					default:
						throw new IllegalArgumentException("Invalid local browser: " + browser);
				}
			}

            // Common setup
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://testautomationpractice.blogspot.com/");
            Thread.sleep(10000);  // 10s minimum for video
            driver.manage().window().maximize();

            System.out.println("Browser setup complete: " + browser + " (" + executionEnv + ")");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}