package dibimbing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // Lokator input dan tombol login (disesuaikan dari inspect)
    private By emailField = By.id("input-email-login");
    private By passwordField = By.id("input-password-login");
    private By loginButton = By.id("btn-login");
    private By registerLink = By.id("link-register");

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Method untuk login
    public void login(String email, String password) {
        type(emailField, email);
        type(passwordField, password);
        click(loginButton);
    }

    // Method untuk verifikasi login berhasil
    public boolean isLoginSuccess() {
        try {
            By dashboardIndicator = By.xpath("//p[text()='Active Issue']");
            waitForElementVisible(dashboardIndicator);
            return driver.findElement(dashboardIndicator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public void clickRegisterLink() {
        click(registerLink);
    }

}