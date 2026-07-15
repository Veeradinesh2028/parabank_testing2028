package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class parabank{

WebDriver driver;

public parabank(WebDriver driver) {
this.driver = driver;
PageFactory.initElements(driver, this);
} 
   
// ---------------- Register ----------------
 
@FindBy(linkText = "Register")
private WebElement registerLink;
  
@FindBy(id = "customer.firstName")
private WebElement firstName;
 
@FindBy(id = "customer.lastName")
private WebElement lastName;
 
@FindBy(id = "customer.address.street")
private WebElement address;
 
@FindBy(id = "customer.address.city")
private WebElement city;
 
@FindBy(id = "customer.address.state")
private WebElement state;
 
@FindBy(id = "customer.address.zipCode")
private WebElement zipCode;
 
@FindBy(id = "customer.phoneNumber")
private WebElement phoneNumber;
 
@FindBy(id = "customer.ssn")
private WebElement ssn;
 
@FindBy(id = "customer.username")
private WebElement username;
 
@FindBy(id = "customer.password")
private WebElement password;
 
@FindBy(id = "repeatedPassword")
private WebElement confirmPassword;
 
@FindBy(xpath = "//input[@value='Register']")
private WebElement registerButton;
 
// ---------------- Login ----------------
 
@FindBy(name = "username")
private WebElement loginUsername;
 
@FindBy(name = "password")
private WebElement loginPassword;
 
@FindBy(xpath = "//input[@value='Log In']")
private WebElement loginButton;
 
// ---------------- Fund Transfer ----------------
 
@FindBy(linkText = "Transfer Funds")
private WebElement transferFunds;
 
@FindBy(id = "amount") 
private WebElement amount;
 
@FindBy(id = "fromAccountId")
private WebElement fromAccount;
 
@FindBy(id = "toAccountId")
private WebElement toAccount;
 
@FindBy(xpath = "//input[@value='Transfer']")
private WebElement transferButton;
 
@FindBy(xpath = "//h1[text()='Transfer Complete!']")
private WebElement transferSuccessMessage;
 
// ---------------- Getters ----------------
 
public WebElement getRegisterLink() {
return registerLink;
}
 
public WebElement getFirstName() {
return firstName;
}
 
public WebElement getLastName() {
return lastName;
}
 
public WebElement getAddress() {
return address;
} 
public WebElement getCity() {
return city;
}
 
public WebElement getState() {
return state;
}
 
public WebElement getZipCode() {
return zipCode; 
}
 
public WebElement getPhoneNumber() {
return phoneNumber;
}
 
public WebElement getSsn() {
return ssn;
}
 
public WebElement getUsername() {
return username;
}
 
public WebElement getPassword() {
return password;
}
 
public WebElement getConfirmPassword() {
return confirmPassword; 
}
 
public WebElement getRegisterButton() {
return registerButton;
}
 
public WebElement getLoginUsername() {
return loginUsername;
}
 
public WebElement getLoginPassword() {
return loginPassword;
}
 
public WebElement getLoginButton() {
return loginButton;
}
 
public WebElement getTransferFunds() {
return transferFunds;
}
 
public WebElement getAmount() {
return amount;
}
 
public WebElement getFromAccount() {
return fromAccount;
}
 
public WebElement getToAccount() {
return toAccount;
}
 
public WebElement getTransferButton() {
return transferButton;
}
 
public WebElement getTransferSuccessMessage() {
return transferSuccessMessage;
}
} 
