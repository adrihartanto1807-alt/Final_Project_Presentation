package dibimbing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TicketPage extends BasePage {

    // 🔹 Locator tombol dan field pada halaman create ticket
    private By createTicketButton = By.id("btn-create-ticket");
    private By titleField = By.id("input-ticket-title"); // ubah sesuai id aslinya
    private By descriptionField = By.id("textarea-ticket-description"); // ubah sesuai id aslinya
    private By submitButton = By.id("btn-submit-ticket");

    // 🔹 Locator notifikasi sukses
    private By successMessage = By.xpath("//*[contains(text(),'Ticket created successfully')]");

    public TicketPage(WebDriver driver) {
        super(driver);
    }

    // Klik tombol Create Ticket
    public void clickCreateTicket() {
        click(createTicketButton);
    }

    // Isi form tiket
    public void createTicket(String title, String description) {
        type(titleField, title);
        type(descriptionField, description);
        click(submitButton);
    }

    // Verifikasi tiket berhasil dibuat
    public boolean isTicketCreated() {
        try {
            waitForUrlContains("/ticket"); // atau sesuaikan path-nya
            return driver.getCurrentUrl().contains("/ticket");
        } catch (Exception e) {
            return false;
        }
    }
}