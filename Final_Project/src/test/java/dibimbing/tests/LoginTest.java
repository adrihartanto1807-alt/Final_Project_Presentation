package dibimbing.tests;

import dibimbing.core.BaseTest;
import dibimbing.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testSuccessfulLogin() {
        // Buka halaman login
        driver.get("https://resonance.dibimbing.id/login");

        // Inisialisasi page object
        LoginPage loginPage = new LoginPage(driver);

        // Jalankan aksi login
        loginPage.login("adrihartanto1807@gmail.com", "user1");

        // Verifikasi hasil
        Assert.assertTrue(loginPage.isLoginSuccess(),
                "User gagal login - URL saat ini: " + driver.getCurrentUrl());
    }
}