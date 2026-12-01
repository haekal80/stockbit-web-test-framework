package stockbit.step_definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import stockbit.pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("The User is on the login page")
    public void the_user_is_on_the_login_page() {
        // login page is opened by the @Before hook
    }

    @When("log in with {string} and {string}")
    public void log_in_with_and(String username, String password) {
        loginPage.inputUsername(username);
        loginPage.inputPassword(password);
        loginPage.clickLogin();
    }

    @Then("the message {string} is shown")
    public void the_message_is_shown(String message) {
        loginPage.verifyMessage(message);
    }
}
