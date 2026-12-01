package stockbit.pages;

import org.openqa.selenium.By;
import stockbit.base.Base;

public class LoginPage extends Base {
    //Locators
    private final By usernameInput = By.xpath("//input[@id='username']");
    private final By passwordInput = By.xpath("//input[@id='password']");
    private final By loginButton = By.xpath("//button[@type='submit']");
    private final By welcomeMessage = By.xpath("//h4[@class='subheader']");

    //Action
    public void inputUsername(String username){typeOn(usernameInput, username);}
    public void inputPassword(String password){typeOn(passwordInput, password);}
    public void clickLogin(){clickOn(loginButton);}
    public void verifyMessage(String message){assertText(welcomeMessage, message);}

}
