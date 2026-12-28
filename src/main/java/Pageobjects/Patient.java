package Pageobjects;


import Base.Basepage;

import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
	public class Patient extends Basepage {

	    public Patient(WebDriver driver) {
	        super(driver);
	    }

	    @FindBy(xpath = "//span[normalize-space()='Patients']")
	    WebElement patientclick;

	    @FindBy(xpath = "/html/body/div/div[2]/div/main/div/div/div[1]/div[2]/button[2]")
	    WebElement registernewpatient;

	    @FindBy(xpath = "//div[@class='w-full bg-slate-50 border border-slate-200 text-slate-700 text-sm px-3 py-2 rounded font-mono']")
	    WebElement systemmrn;

	    @FindBy(xpath = "//input[@name='abhaId']")
	    WebElement abhaid;

	    @FindBy(xpath = "//input[@name='name']")
	    WebElement Full_name;
	    @FindBy(xpath = "//div[text()='Full legal name is  required']")
	    WebElement Full_name_validation;
	    @FindBy(xpath = "//div[text()='\"name\" length must be less than or equal to 100 characters long']")
	    WebElement Full_name_length_validation;
	    
	    @FindBy(xpath = " //div[text()='Date of birth is required']")
	    WebElement Dateofbirth_validation;
	 
	  
	  

	    @FindBy(xpath = "//input[@name='dateOfBirth']")
	    WebElement dateofbirth;

	    @FindBy(xpath = "(//div[@class='h-[38px] px-3 flex items-center gap-1.5 text-xs font-medium text-slate-700 bg-slate-100 border border-slate-300 rounded'])[1]")
	    WebElement age;

	    @FindBy(xpath = "//input[@name='bloodGroup']")
	    WebElement bloodgroup;
	    @FindBy(xpath = "//div[text()='\"bloodGroup\" must be one of [A+, A-, B+, B-, AB+, AB-, O+, O-, , null]']")
	    WebElement bloodgroup_validation;  
	    
	    
	    
	    


	    @FindBy(xpath = "(//button[@type='button'])[9]")
	    WebElement gender;

	    @FindBy(xpath = "(//button[@type='button'])[10]")
	    WebElement genderfemale;

	    @FindBy(xpath = "(//button[@type='button'])[11]")
	    WebElement genderother;

	    @FindBy(xpath = "//input[@name='phone']")
	    WebElement phonenumber;
	    @FindBy(xpath = "//p[text()='Mobile number is required']")
	    WebElement Empty_phonenumber_validation;
	    @FindBy(xpath = "//p[text()='Mobile number must be exactly 10 digits']")
	    WebElement phonenumber_length_validation;
	    @FindBy(xpath = "//p[text()='Mobile number must be exactly 10 digits']")
	    WebElement phonenumber_max10digit_validation;
	    @FindBy(xpath = "//input[@name='alternatePhone']")
	    WebElement alter_phonenumber;

	    @FindBy(xpath = "//input[@name='email']")
	    WebElement emailaddress;
	    @FindBy(xpath = "//div[text()='\"email\" must be a valid email']")
	    WebElement primary_emailaddress_validation;
	  

	    @FindBy(xpath = "//input[@name='address']")
	    WebElement address;

	    @FindBy(xpath = "//input[@name='city']")
	    WebElement city;

	    @FindBy(xpath = "//input[@name='pincode']")
	    WebElement pincode;

	    @FindBy(xpath = "//*[@id='root']/div[2]/div/main/div/div/div/div[1]/form/div[2]/div[5]/div[3]/div[2]")
	    WebElement locality_matched;

	    @FindBy(xpath = "//span[text()='Save & Book Appointment']")
	    WebElement saveandbookappointment;

	    @FindBy(xpath = "(//button[@type='button'])[27]")
	    WebElement confirm_and_bookappointment;


	    public void click_patients() {
	        click(patientclick);
	    }

	    public void new_patient_register() {
	        click(registernewpatient);
	    }

	    public void mrn_verify() {
	        System.out.println(getText(systemmrn));
	    }

	    public void health_id(String id) {
	        sendKeys(abhaid, id);
	    }

	    public void name(String Name) {
	        sendKeys(Full_name, Name);
	    }

	    public void date_of_birth(String DOB) {
	        sendKeys(dateofbirth, DOB);
	    }

	    public void Age() {
	        System.out.println(getText(age));
	    }

	    public void blood(String blood_group) {
	        sendKeys(bloodgroup, blood_group);
	    }

	    public void Gender(String GENDER) {

	        if (GENDER.equalsIgnoreCase("Male")) {
	            click(gender);
	        }
	        else if (GENDER.equalsIgnoreCase("Female")) {
	            click(genderfemale);
	        }
	        else if (GENDER.equalsIgnoreCase("Other")) {
	            click(genderother);
	        }
	        else {
	            throw new IllegalArgumentException(
	                "Invalid gender value: " + GENDER
	            );
	        }
	    }

	    public void phone_number(String Mobile_number) {
	        sendKeys(phonenumber, Mobile_number);
	    }

	    public void Alterphone_number(String Alter_Mobile_number) {
	        sendKeys(alter_phonenumber, Alter_Mobile_number);
	    }

	    public void Emailaddress(String EMAIL) {
	        sendKeys(emailaddress, EMAIL);
	    }

	    public void Address(String ADDRESS) {
	        sendKeys(address, ADDRESS);
	    }

	    public void City(String CITY) {
	        sendKeys(city, CITY);
	    }

	    public void Pincode(String PINCODE) {
	        sendKeys(pincode, PINCODE);
	    }

	    public void Locatlitymatch() {
	        System.out.println(getText(locality_matched));
	    }

	    public void save() {
	        click(saveandbookappointment);
	    }

	    public void Confirmappointment() {
	        click(confirm_and_bookappointment);
	    }
	    public void patient_name_validation() {
	    	try {
	    	if(Full_name_validation.isDisplayed()) {
	    	getText(Full_name_validation);
	    	}else if(Full_name_length_validation.isDisplayed()){
	    		getText(Full_name_length_validation);
	    		
	    	}
	    }catch(NoSuchElementException e) {
	    	System.out.println("Patient name correct");
	    }
	    }
	    public void Dateofbirth_validations() {
	    	try {
	    	if(Dateofbirth_validation.isDisplayed()) {
	    		getText(Dateofbirth_validation);
	    	}
	    	}catch(NoSuchElementException e) {
	    		System.out.println("Date of birth is correct");
	    	}
	    	
	    }
	    public void bloodgroup_validations() {
	    	try {
	    	if(bloodgroup_validation.isDisplayed()) {
	    		getText(bloodgroup_validation);
	    	}
	    	}catch(NoSuchElementException e) {
	    		System.out.println("Bloodgroup correct");
	    	}
	    }
	    public void phonenumber_validations() {
	    	try {
	    	if(Empty_phonenumber_validation.isDisplayed()) {
	    		getText(Empty_phonenumber_validation);
	    		
	    	}else if (phonenumber_length_validation.isDisplayed()) {
	    		getText(phonenumber_length_validation);
	    	}else if(phonenumber_max10digit_validation.isDisplayed()) {
	    		getText(phonenumber_max10digit_validation);
	    	}
	    }catch(NoSuchElementException e) {
	    	System.out.println("phonenumber correct");
	    }
	    }
	    
	    public void primaryemail_validations() {
	    	try {
	    	if(primary_emailaddress_validation.isDisplayed()) {
	    		getText(primary_emailaddress_validation);
	    	}
	    }catch(NoSuchElementException e) {
	    	System.out.println("email correct");
	    }
	}
	}



