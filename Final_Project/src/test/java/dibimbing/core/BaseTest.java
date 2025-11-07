package dibimbing.core;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        DriverManager.initDriver("chrome");
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.get("https://resonance.dibimbing.id/login");
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
