package Testcases;



	import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Pageobjects.Appointment;
import Pageobjects.Login;
import Pageobjects.Patient;
import Reports.ExtentReportManager;
import Utility.Dataproviders;

	@Listeners(ExtentReportManager.class)
	public class Testcaseall extends Baseclass {

	    @Test(dataProvider = "loginData",
	          dataProviderClass = Dataproviders.class)

	    public void entercredentials(
	            String Email,
	            String Password,
	            String ABHANationalHealthID,
	            String FullLegalName,
	            String DateofBirth,
	            String BloodGroup,
	            String SexRecordedatBirth,
	            String PrimaryMobilePhone,
	            String AlternateContactCaregiver,
	            String PrimaryEmailAddress,
	            String ResidentialStreetAddress,
	            String CityStateProvince,
	            String PostalPINCode,
	            String AppointmentDate,
	            String SelectAppointmentSlot,
	            String PatientProfile,
	            String EncounterType,
	            String source,
	            String  Frequency,
	            String Interval,
	            String Count,
	            String ServiceVisitCategory
	    ) throws InterruptedException {

	        // 1. Login
	        Login login = new Login(driver);

	        login.enter_work_email(Email);
	        login.enter_password(Password);
	        login.click_signin();
	       login.Validations();

	        // 2. Patient Registration
	        Patient patient = new Patient(driver);

	        patient.click_patients(); 
	        patient.new_patient_register();
	        patient.mrn_verify();

	        patient.health_id(ABHANationalHealthID);
	        patient.name(FullLegalName);
	        patient.date_of_birth(DateofBirth);
	        patient.Age();
	        patient.blood(BloodGroup);
	        patient.Gender(SexRecordedatBirth);

	        patient.phone_number(PrimaryMobilePhone);
	        patient.Alterphone_number(AlternateContactCaregiver);
	        patient.Emailaddress(PrimaryEmailAddress);
	        patient.Address(ResidentialStreetAddress);
	        patient.City(CityStateProvince);
	        patient.Pincode(PostalPINCode);

	        patient.Locatlitymatch();
	        patient.save();
	        patient.patient_name_validation();
	        patient.Dateofbirth_validations();
	        patient.bloodgroup_validations();
	        patient.phonenumber_validations();
	        patient.primaryemail_validations();

	        // 3. Screenshot after patient save
	        captureScreenshot("Patient_details_verification");

	        patient.Confirmappointment();

	        // 4. Appointment Booking
	        Appointment appointment = new Appointment(driver);

	        appointment.Newappointment();
	        appointment.Appointmentdate(AppointmentDate);
	        appointment.appointmentslot(SelectAppointmentSlot);
	        appointment.patientsearch(PatientProfile);

	        appointment.encounter(
	                EncounterType,
	                source,
	                Frequency,
	                Interval,
	                Count
	        );

	        appointment.servicevisit(ServiceVisitCategory);

	        appointment.remarks();

	       
	         appointment.confirmAppointment();
	         captureScreenshot("Appointment_confirm");
	    }
	}


