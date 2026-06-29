package stepdefinitions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import pages.LoginPage;
import com.microsoft.playwright.BrowserType;
import static org.junit.Assert.assertTrue;

public class LoginSteps {
    private Playwright playwright;
    private Browser browser;
    private Page page;
    private LoginPage loginPage;

    private String username;
    private String password;

    @Given("user is on the login page")
    public void openLoginPage(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(false)
        );
        page = browser.newPage();
        loginPage = new LoginPage(page);

        page.navigate("https://www.saucedemo.com/");
    }

    @When("user enters username {string}")
    public void enterUsername(String username){
        this.username = username;
    }

    @When("user enters password {string}")
    public void enterPassword(String password){
        this.password = password;
    }

    @When("user clicks the login")
    public void clickLogin(){
        loginPage.login(username, password);
    }

    @Then("product page should appear")
    public void verifyProductPage(){
        assertTrue(page.locator(".inventory_list").isVisible());
    }

    @Then("the URL should contain \"inventory.html\"")
    public void verifyInventoryUrl(){
        assertTrue(page.url().contains("inventory.html"));
    }

    @After
    public void closeBrowser(){
        if(browser != null){
            browser.close();
        }

        if(playwright != null){
            playwright.close();
        }
    }
}