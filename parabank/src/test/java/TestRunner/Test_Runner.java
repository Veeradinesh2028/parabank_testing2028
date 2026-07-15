package TestRunner;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import Base.BaseClass;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

	
	@RunWith(Cucumber.class)  
	@CucumberOptions( 
	features = "src\\test\\java\\feature",
	glue = "Steps",
	 
	dryRun = false,
	 
	
	 
	plugin = {
	 
	"pretty",
	 
	"html:target/CucumberReport.html",
	 
	"json:target/Cucumber.json",
	 
	"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
	 
	},
	 
	monochrome = true
	  
	)
	 
	public class Test_Runner extends BaseClass {
	  
	@BeforeClass 
	 
	public static void Startup() {  
	browserLaunch(); 
	maximize();  
	} 
	 
	@AfterClass
	public static void end() {
	//driver.quit(); 
	} 
	}

