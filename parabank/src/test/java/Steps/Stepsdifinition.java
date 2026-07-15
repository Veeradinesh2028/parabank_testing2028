package Steps;

import org.junit.Assert;
import org.openqa.selenium.WebElement;

import Base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.parabank;

public class Stepsdifinition extends BaseClass {
	 
parabank p;
 
String username = "veera123";
String password = "Admin123";
 
@Given("User launches the ParaBank application")
public void user_launches_the_para_bank_application() {
 
launchBrowser();
maximize();
openUrl("https://parabank.parasoft.com/parabank/index.htm");
applyImplicitWait(10);
 
p = new parabank(driver);
}
 
 
 
private void launchBrowser() {
	// TODO Auto-generated method stub
	
}



private void applyImplicitWait(int i) {
	// TODO Auto-generated method stub
	
}



@When("User clicks on Register")
public void user_clicks_on_register() {
p.getRegisterLink().click();
}
 
@When("User enters all the required registration details")
public void user_enters_all_the_required_registration_details() {
p.getFirstName().sendKeys("veera");
p.getLastName().sendKeys("dinesh");
p.getAddress().sendKeys("dharapuram");
p.getCity().sendKeys("dharapuram");
p.getState().sendKeys("Tamil Nadu");
p.getZipCode().sendKeys("638656");
p.getPhoneNumber().sendKeys("9876543210");
p.getSsn().sendKeys("123456789");
p.getUsername().sendKeys("rehana123");
p.getPassword().sendKeys("Admin123");
p.getConfirmPassword().sendKeys("Admin123");
}
 
@When("User clicks the Register button")
public void user_clicks_the_register_button() {
p.getRegisterButton().click();
}
 
 
 
 
 
@Then("User account should be created successfully")
public void user_account_should_be_created_successfully() {
 
System.out.println(driver.getCurrentUrl());
System.out.println(driver.getTitle());
}
 
 
@Given("User is on the Login page")
public void user_is_on_the_login_page() {
openUrl("https://parabank.parasoft.com/parabank/index.htm");
 
p = new parabank(driver);
}
 
@When("User enters the registered username and password")
public void user_enters_the_registered_username_and_password() {
p.getLoginUsername().sendKeys("veera123");
p.getLoginPassword().sendKeys("Admin123");
}
 
@When("User clicks the Login button")
public void user_clicks_the_login_button() {
p.getLoginButton().click();
}
 
@Then("User should be logged in successfully")
public void user_should_be_logged_in_successfully() {
Assert.assertTrue(driver.getTitle().contains("ParaBank"));
}
 
@Given("User is logged into the application")
public void user_is_logged_into_the_application() {
p = new parabank(driver);
}
 
@When("User clicks on Transfer Funds")
public void user_clicks_on_transfer_funds() {
p.getTransferFunds().click();
}
 
@When("User selects the From Account")
public void user_selects_the_from_account() {
selectByIndex(p.getFromAccount(), 0);
}
 
private void selectByIndex(WebElement fromAccount, int i) {
	// TODO Auto-generated method stub
	
}



@When("User selects the To Account")
public void user_selects_the_to_account() {
selectByIndex(p.getToAccount(), 0);
}
 
@When("User enters the transfer amount")
public void user_enters_the_transfer_amount() {
p.getAmount().sendKeys("500");
}
 
@When("User clicks the Transfer button")
public void user_clicks_the_transfer_button() {
p.getTransferButton().click();
}
 
@Then("Fund transfer should be completed successfully")
public void fund_transfer_should_be_completed_successfully() {
 
System.out.println(driver.getCurrentUrl());
System.out.println(driver.getTitle());
}
}
