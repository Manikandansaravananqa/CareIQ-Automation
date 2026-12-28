package Pageobjects;


	import Base.Basepage;

	import java.util.List;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.ui.Select;

	public class Appointment extends Basepage {

	    public Appointment(WebDriver driver) {
	        super(driver);
	    }

	    @FindBy(xpath = "(//button[normalize-space()='New Appointment'])[1]")
	    WebElement newappointment;

	    @FindBy(xpath = "//input[@name='appointmentDate']")
	    WebElement appointment_date;

	    @FindBy(xpath = "//*[@id=\"root\"]/div[2]/div/main/main/div[2]/div/form/div[1]/div[3]/div[2]/select")
	    WebElement appointment_;

	    @FindBy(xpath = "//input[@placeholder='Search patient by name or MRN']")
	    WebElement patient_profile;
	    @FindBy(xpath = "//*[@id=\"root\"]/div[2]/div/main/main/div[2]/div/form/div[2]/div[1]/div[2]/div[2]/button[2]")
	    WebElement patient_profile_click;

	    @FindBy(xpath = "//button[text()='Single Encounter']")
	    WebElement single_encounter;

	    @FindBy(xpath = "//select[@name='bookingChannel']")
	    WebElement single_appointmentsource;

	    @FindBy(xpath = "(//button[@type='button'])[51]")
	    WebElement recurring_series;

	    @FindBy(xpath = "//select[@name='frequency']")
	    WebElement recurring_frequency;

	    @FindBy(xpath = "//input[@name='interval']")
	    WebElement recurring_interval;

	    @FindBy(xpath = "//input[@name='count']")
	    WebElement recurring_count;

	    @FindBy(xpath = "//button[text()='Follow-up Review']")
	    WebElement service_foloowup_review;

	    @FindBy(xpath = "//button[text()='Initial Evaluation']")
	    WebElement service_initial_evaluation;

	    @FindBy(xpath = "//button[text()='Pre-op Clearance']")
	    WebElement service_prop_clearance;

	    @FindBy(xpath = "//button[text()='Diagnostic Review']")
	    WebElement service_diagnostic_review;

	    @FindBy(xpath = "(//button[@type='button'])[57]")
	    WebElement bookingchannel_walkin;

	    @FindBy(xpath = "(//button[@type='button'])[58]")
	    WebElement bookingchannel_phoncall;

	    @FindBy(xpath = "(//button[@type='button'])[59]")
	    WebElement bookingchannel_webportal;

	    @FindBy(xpath = "(//button[@type='button'])[60]")
	    WebElement bookingchannel_patientapp;

	    @FindBy(xpath = "(//button[@type='button'])[61]")
	    WebElement bookingchannel_ehrreferral;

	    @FindBy(xpath = "//textarea[@name='remarks']")
	    WebElement intake_remarks;

	    @FindBy(xpath = "//button[@type='submit']")
	    WebElement confirm_and_bookappointment;

	    @FindBy(xpath = "//*[@id='root']/div[2]/div/main/main/div[2]/div/form/div[2]/div[1]/div[2]/div[2]/button[2]")
	    WebElement patientselect;


	  
	    public void Newappointment() {
	        click(newappointment);
	    }

	  
	    public void Appointmentdate(String date) {
	        sendKeys(appointment_date, date);
	    }

	  
	    public void appointmentslot(String slot) {

	        waitForVisibility(appointment_);

	        Select select = new Select(appointment_);

	        select.selectByVisibleText(slot);
	    }

	  
	    public void patientsearch(String patient_name) {

	        sendKeys(patient_profile, patient_name);

	        click(patientselect);
	       // waitForVisibility(patient_profile_click);
	       // click(patient_profile_click);
	    }

	 
	    public void encounter(
	            String encounter,
	            String source,
	            String Frequency,
	            String interval,
	            String Count) {

	        if (encounter.equalsIgnoreCase("Single Encounter")) {

	            click(single_encounter);

	            waitForVisibility(single_appointmentsource);

	            Select sourceSelect =
	                new Select(single_appointmentsource);

	            sourceSelect.selectByVisibleText(source);

	        }

	        else if (encounter.equalsIgnoreCase("Recurring series")) {

	            click(recurring_series);

	            waitForVisibility(recurring_frequency);

	            Select frequencySelect =
	                new Select(recurring_frequency);

	            frequencySelect.selectByVisibleText(Frequency);

	            sendKeys(recurring_interval, interval);

	            sendKeys(recurring_count, Count);
	        }

	        else {
	            throw new IllegalArgumentException(
	                "Invalid encounter type: " + encounter
	            );
	        }
	    }

	    
	    public void servicevisit(String service) {

	        if (service.equalsIgnoreCase("Follow-up Review")) {
	            click(service_foloowup_review);
	        }

	        else if (service.equalsIgnoreCase("Initial Evaluation")) {
	            click(service_initial_evaluation);
	        }

	        else if (service.equalsIgnoreCase("Pre-op Clearance")) {
	            click(service_prop_clearance);
	        }

	        else if (service.equalsIgnoreCase("Diagnostic Review")) {
	            click(service_diagnostic_review);
	        }

	        else {
	            throw new IllegalArgumentException(
	                "Invalid service: " + service
	            );
	        }
	    }

	
	    public void remarks() {

	        waitForVisibility(intake_remarks);

	        System.out.println(
	            intake_remarks.getAttribute("value")
	        );
	    }

	  
	    public void confirmAppointment() {
	        click(confirm_and_bookappointment);
	    }
	}




