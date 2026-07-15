package Base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public static WebDriver driver;
	 
	//======BROWSER======
	public static WebDriver browserLaunch() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		return driver ;
	}
    public static void maximize() {
    	driver.manage().window().maximize(); 
    }
   public static void clickOnElement(WebElement element) {
	   element.click();
   }
    //=======OPEN URL======
    public static void geturl() {
    	driver.get(null);
    }
    public static void openUrl(String url) {
    	driver.get(url);
    }
    
    //=======IMPLICIT WAIT====
    public static void impilciwait() {
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }
    
    //=======EXPLIT WAIT======
    public static WebElement elementWait(By locator) {
    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
    	return 
    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    //========JAVASCRIPT CLICK====
    public static void jsClick(WebElement element) {
    	JavascriptExecutor js = (JavascriptExecutor)driver;
    	js.executeScript("arguments[0].clik();",element);
    }
    
    //=========SEND KEYS=====
    public static void sendkeys(WebElement element, String value) {
    	element.sendKeys(value);
    }
    
    //==========CLICK======
    public static void click(WebElement element) {
    	element.click();
    }
    
    //====CLEAR=======
    public static void clear(WebElement element) {
         element.clear();	
    }
    
    //=====GET TEXT==========
    public static String getText(WebElement element) {
		return element.getText();
    }
    
    //=====GET ATTRIBUTE===========
    public static String getAttribute(WebElement element,String name) {
		return element.getAttribute(name);
    }
    
    //====GET TITTLE=====
    public static String getTittle() {
		return driver.getTitle();
    }
    
    //=====ALERTACCEPT=======
    public static void alartAccepct() {
    	driver.switchTo().alert().accept();
    }
    
    //=======ALERTDISMISS=========
    public static void alartDismiss() {
    	driver.switchTo().alert().dismiss();
    }
    
    //========ALERTSENDKEYS=========
    public static void alertSendkeys(String name) {
    	driver.switchTo().alert().sendKeys(name);
    }
    
    //========ALERTGETTEX===
    public static String alertText() {
		return 
				driver.switchTo().alert().getText();
	}
    
    //==FRAME BY INDEX=====
    public static void fram(int index) {
    	driver.switchTo().frame(index);
    }
    
    //=====FRAM BY NAME=====
    public static void fram(String name) {
    	driver.switchTo().frame(name);
    }
    
    //======FRAM BY ELEMENT========
    public static void fram(WebElement element) {
    	driver.switchTo().frame(element);
    }
    
    //===DEFAULT CONTENT=====
    public static void defaultContent() {
    	driver.switchTo().defaultContent();
    }
    
    //===WINDOW HANDLE========
    public static String windowHandle() {
    	return driver.getWindowHandle();
    	}

    //===NAVIGATE======
    public static void refresh() {
    	driver.navigate().refresh();
    }
    public static void back() {
    	driver.navigate().back();
    }
    public static void forword() {
    	driver.navigate().forward();
    }
    
    //=====ENTERKEY====
    public static void enter(WebElement element) {
    	element.sendKeys(Keys.ENTER);
    }
    
    //==CLOSE BROWSER=====
    public static void close() {
    	driver.close();
    }
    
    //==QUITBROWSER==== 
    public static void quit() { 
    	driver.quit();
    }

    public void selectByVisibleText(WebElement element, String text) {
    	Select select = new Select(element);
    	select.selectByVisibleText(text);
    }
    public void enterText(WebElement element, String value) {
         element.clear();
         element.sendKeys(value);
         
    }
}
