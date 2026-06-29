package pages;
import com.microsoft.playwright.Page;


public class LoginPage {
    private Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void login(String username , String password) {
        page.locator("[id=\"user-name\"]").fill(username);
        page.locator("[id=\"password\"]").fill(password);
        page.locator("[id=\"login-button\"]").click();
    }
}