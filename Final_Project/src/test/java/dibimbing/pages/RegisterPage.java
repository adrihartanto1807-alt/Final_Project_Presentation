package dibimbing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private By usernameField = By.id("input-name-register");
    private By emailField = By.id("input-email-register");
    private By registerButton = By.id("btn-register");
    private By successNotification = By.xpath("//*[contains(text(), 'berhasil')]");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void register(String username, String email, String password) {
        type(usernameField, username);
        type(emailField, email);
        click(registerButton);
    }

    public boolean isRegisterSuccess() {
        try {
            Thread.sleep(2000); // kasih jeda untuk submit form
            return !driver.findElements(registerButton).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }
}
