package Pageobjects;


import Base.Basepage;

import static org.testng.Assert.fail;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
	public class Login extends Basepage {

	    public Login(WebDriver driver) {
	        super(driver);
	    }

	    @FindBy(xpath = "//input[@id=':r0:']")
	    WebElement work_email_address;
 
	    @FindBy(xpath = "//input[@id=':r1:']")
	    WebElement password;

	    @FindBy(xpath = "//button[normalize-space()='Sign In to Clinic Console']")
	    WebElement signin_to_clinic;
	    @FindBy(xpath = "//div[text()='\"email\" must be a valid email']")
	    WebElement work_email_address_validation;
	    @FindBy(xpath = "//div[text()='\"password\" is not allowed to be empty']")
	    WebElement password_validation;
	    @FindBy(xpath = "//span[text()='Invalid email or password']")
	    WebElement invalid_email_password;
	 String Expected_email_validation="\"email\" must be a valid email";
	 String Expected_password_validation ="\"password\" is not allowed to be empty";
	 String Expected_email_password_validation ="Invalid email or password";

	    public void enter_work_email(String work_email) {
	    	if(work_email!=null) {
	        sendKeys(work_email_address, work_email);
	        
	    	}
	    		
	    	
	    }

	    public void enter_password(String enterpassword) {
	    	if(enterpassword!=null) {
	    		sendKeys(password, enterpassword);
	    	}
	       
	    }

	    public void click_signin() {
	        click(signin_to_clinic);
	    }
	    
	    public void Validations()  {
	    	
	    	
	   
	    	 if(work_email_address_validation.isDisplayed()){
	    	 		
	    	 	
	    		System.out.println(getText(work_email_address_validation));
	    		
	   	}else {
	   		System.out.println("ne email validation");
	   	}
	   	
	    		
	   
	   	if(password_validation.isDisplayed()){
	   System.out.println(getText(password_validation));
	    		} else {
	    			System.out.println("no password validation");
	    		}
	     
	    	 if(invalid_email_password.isDisplayed()){
	    		
	    	
	    		System.out.println(getText(invalid_email_password));
	    	}else {
	    		System.out.println("no vlaidation");
	    	}
	    	 
	    		
	    
	    
	    	
	    	 
	    	 }
	
	
	

	    	
	    
	    	}
	   
