package dibimbing.tests;

import dibimbing.core.BaseTest;
import dibimbing.pages.LoginPage;
import dibimbing.pages.TicketPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TicketTest extends BaseTest {

    @Test
    public void testCreateTicketSuccess() {
        // 1️⃣ Login terlebih dahulu
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("adrihartanto1807@gmail.com", "user1");

        // 2️⃣ Akses halaman Ticket
        TicketPage ticketPage = new TicketPage(driver);
        ticketPage.clickCreateTicket();

        // 3️⃣ Isi data tiket
        ticketPage.createTicket("Issue Automation Test", "Deskripsi test otomatis");

        // 4️⃣ Verifikasi hasil
        Assert.assertTrue(ticketPage.isTicketCreated(),
                "Gagal membuat tiket — pesan sukses tidak muncul!");
    }
}