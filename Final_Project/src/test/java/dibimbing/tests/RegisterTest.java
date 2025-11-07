package dibimbing.tests;

import dibimbing.core.BaseTest;
import dibimbing.pages.LoginPage;
import dibimbing.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class RegisterTest extends BaseTest {

    @Test
    public void testSuccessfulRegister() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        RegisterPage registerPage = new RegisterPage(driver);

        // bikin unique username & email biar tidak bentrok
        String uniqueId = String.valueOf(System.currentTimeMillis());
        String username = "testuser" + uniqueId;
        String email = "test" + uniqueId + "@mail.com";
        String password = "Password123!";

        registerPage.register(username, email, password);

        Assert.assertTrue(registerPage.isRegisterSuccess(),
                "Register gagal – pesan sukses tidak muncul atau tidak redirect ke login!");
    }
}
