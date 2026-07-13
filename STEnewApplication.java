package com.tula.qa.application.stepDefs.STENewApplication;

import com.tula.qa.application.pages.DashboardPage;
import com.tula.qa.application.pages.STENewApplicationPage;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class STEnewApplication {

    DashboardPage dashboardPage = new DashboardPage();
    STENewApplicationPage steNewApplication = new STENewApplicationPage();

    @When("I Click on the Search Menu Option for searching STE application")
    public void i_Click_on_the_Search_Menu_Option_STE() {

        dashboardPage.search_option();
    }
    @When("I Click on the STE module")
     public void i_Click_on_the_STE_module() {

        dashboardPage.STENew_Application_text_click();

    }
    @Then("Click Add new button in the STE application screen")
    public void click_Add_new_button_in_the_STE_application_screen() throws InterruptedException {
        Thread.sleep(5000);
        steNewApplication.AddNewbutton();

    }
    @Then("I enter Application Reference Number")
    public void i_enter_Application_Reference_Number() {
        steNewApplication.ApplicationRefNumber();

    }
    @Then ("I click Old Employee or new Employee radio button")
    public void i_click_Old_Employee_or_new_Employee_radio_button() {

        steNewApplication.OldEmployee();

    }
    @Then("I enter NID number")
    public void i_enter_NID_number() {
        steNewApplication.NIDNumber();

    }
    @Then ("I upload Resume or CV")
    public void i_upload_Resume_or_CV() {
        steNewApplication.setUploadResume();
    }
    @Then ("I enter Type of Appointment")
    public void i_enter_Type_of_Appointment() {
        steNewApplication.TypeOfAppointment();

    }
//    @Then ("I enter Designation")
//    public void i_enter_Designation() {
//        steNewApplication.Designation();

    //}
    @Then ("I upload photo of the employee")
    public void i_upload_photo_of_the_employee() {
        steNewApplication.SetUploadPhoto();
    }
    @Then ("I enter Salutation")
    public void i_enter_Salutation() {
        steNewApplication.setSelectSalutationInName();

    }
    @Then("I enter Employee Name")
    public void i_enter_Employee_Name() {
        steNewApplication.NameoftheEmployee();

    }
    @Then ("I enter Father's or Husband's Name")
    public void i_enter_Father_s_or_Husband_s_Name() {
        steNewApplication.FathersHusbandname();

    }
    @Then ("I enter Aadhaar number")
    public void i_enter_Aadhaar_number() {
        steNewApplication.SetAadharNumber();

    }
    @Then ("I enter PAN number")
    public void i_enter_PAN_number() {
        steNewApplication.PAN();

    }
    @Then ("I select date of birth from the calendar dropdown")
    public void i_select_date_of_birth_from_the_calendar_dropdown() {

        steNewApplication.DOB();

    }
    @Then ("I select caste from the dropdown")
    public void i_select_caste_from_the_dropdown() {
        steNewApplication.CasteField();

    }
    @Then("I enter contact number")
    public void i_enter_contact_number() {
        steNewApplication.ContactNo();

    }
    @Then ("I enter email id")
    public void i_enter_email_id() {
        steNewApplication.EmailId();

    }
    @Then ("I enter present address")
    public void i_enter_present_address() {
        steNewApplication.PresentAddress();

    }
    @Then ("I select same as present address checkbox")
    public void i_select_same_as_present_address_checkbox() {
        steNewApplication.SamePermanantAddress();

    }
    @Then ("I select Blood group from the dropdown")
    public void i_select_Blood_group_from_the_dropdown() {
        steNewApplication.BloodGroup();
    }
    @Then ("I select Blood group RH from the dropdown")
    public void i_select_Blood_group_RH_from_the_dropdown() {
        steNewApplication.BloodRH();
    }
    @Then("I select ICSR or Non ICSR radio button")
    public void i_select_ICSR_or_Non_ICSR_radio_button() {
        steNewApplication.ICSRStaff();
    }
    @Then("I select Nationality from the dropdown")
    public void i_select_Nationality_from_the_dropdown() {
        steNewApplication.Nationality();

    }
    @Then ("I select Physically challenged from the dropdown")
    public void i_select_Physically_challenged_from_the_dropdown() {
        steNewApplication.PhysicallyChallenged();
    }
    @Then ("I select Related to Any employee at IIT madras from the dropdown")
    public void i_select_Related_to_Any_employee_at_IIT_madras_from_the_dropdown() {
        steNewApplication.RelatedToAnyEmployee();

    }
    @Then ("I select Application receive date from the calendar dropdown")
    public void i_select_Application_receive_date_from_the_calendar_dropdown() {
        steNewApplication.ApplicationreceiveDate();

    }
    @Then ("I click Consolidated or Fellowship pay radio button")
    public void i_click_Consolidated_or_Fellowship_pay_radio_button() {
        steNewApplication.ConsolidatedPay();

    }
    @Then ("I select IITM Pensioner or CSIR staff")
    public void i_select_IITM_Pensioner_or_CSIR_staff() {
        steNewApplication.IITMPensionerORCSIRStaff();
    }
    @Then("I select MS or PhD from the dropdown")
    public void i_select_MS_PhD_from_the_dropdown() {
        steNewApplication.MSORPHd();
        
    }
    @Then("I select Project Number from the dropdown")
    public void i_select_project_number_from_the_dropdown() {
        steNewApplication.setProjectNumberField();
    }
    @Then("I select Medical from the dropdown")
    public void i_select_Medical_from_the_dropdown() {

        steNewApplication.Medical();

    }
    @Then("I Select Designation code from the dropdown")
    public void i_select_Designation_code_from_the_dropdown() {
        steNewApplication.DesignationCode();

    }
    @Then("I select Appointment start date from the dropdown")
    public void i_select_Appointment_start_date_from_the_dropdown() {
        steNewApplication.AppointmentStartDate();

    }
    @Then("I select Appointment end date from the dropdown")
    public void i_select_Appointment_end_date_from_the_dropdown() {
        steNewApplication.AppointmentEndDate();

    }
    @Then ("I enter Salary")
    public void i_enter_Salary() {

        steNewApplication.Salary();
    }
    @Then("I enter HRA")
    public void i_enter_HRA() {
        steNewApplication.HRA();

    }
    @Then ("I select Requested by from the dropdown")
    public void i_select_Requested_by_from_the_dropdown() {
        steNewApplication.AutofillRequestedbyPI();

    }
    @Then("I enter Employee Workplace")
    public void i_enter_Employee_Workplace() {
        steNewApplication.EmployeeWorkplace();

    }
//    @Then("I click project Fund availability to check project fund availability")
//    public void i_click_project_Fund_availability_to_check_project_fund_availability() {
//
//        steNewApplication.ProjectFundAvailability();
//
//    }
    @Then("I enter PI Justification/Remarks")
    public void i_enter_PI_Justification_Remarks() {
        steNewApplication.UploadPIJustificationFile();;
        steNewApplication.PIJustificationRemarks();

    }
    @Then("I enter Bank Account details")
    public void i_enter_Bank_details() {
        steNewApplication.BankName();
        steNewApplication.BankAccountNo();
        steNewApplication.IFSCCode();

    }
    @Then("I select Qualification in Qualification section from the dropdown")
    public void QualificationSection() {
        steNewApplication.Qualification();
        steNewApplication.DegreeCourse();
        steNewApplication.Discipline();
        steNewApplication.UniversityORInstitution();
        steNewApplication.YearOfPassing();
        steNewApplication.MarkType();
        steNewApplication.MarksORCGPA();
        steNewApplication.DegreeAttachment1();
        steNewApplication.Remarks1();

    }
    @Then("I click add new button for adding new qualification")
    public void i_click_add_new_button_for_adding_new_qualification() {

        steNewApplication.Qualification1();
        steNewApplication.Course1();
        steNewApplication.Discipline1();
        steNewApplication.UniversityORInstitution1();
        steNewApplication.YearOfPassing1();
        steNewApplication.MarkType1();
        steNewApplication.MarksORCGPA1();
        steNewApplication.DegreeCertificate1();
        steNewApplication.Remarks2();

    }
    @Then("I click Gate score yes or no")
    public void i_click_Gate_score_yes_or_no() {
        steNewApplication.GateScoreNo();

    }
    @Then("I enter all the details in Details of experience")
    public void i_enter_all_the_details_in_Details_of_experience() {
        steNewApplication.SelectType();
        steNewApplication.Organization();
        steNewApplication.Designation();
        steNewApplication.FromDate();
        steNewApplication.ToDate();
        steNewApplication.SalaryDrawnPerMonth();
        steNewApplication.ExperienceCertificate1();
        steNewApplication.ExperienceRemarks();
    }
    @Then("I click Add new button for adding new experience")
    public void i_click_Add_new_button_for_adding_new_experience() {

        steNewApplication.SelectType11();
        steNewApplication.Organization1();
        steNewApplication.Designation1();
        steNewApplication.FromDate1();
        steNewApplication.ToDate1();
        steNewApplication.SalaryDrawnPerMonth1();
        steNewApplication.ExperienceCertificate2();
        steNewApplication.ExperienceRemarks1();

    }
    @Then("I click next button to go to the next tab")
    public void i_click_next_button_to_go_to_the_next_tab() {
        steNewApplication.NextButton();

    }
    @Then("I click deviation part")
    public void i_click_deviation_part() {
        steNewApplication.NoteToPI();

    }
    @Then("I click send for clarification button")
    public void i_click_send_for_clarification_button() {
        steNewApplication.SendforClarification1();

    }
    @Then("I enter To mail")
    public void i_enter_To_mail() {
        steNewApplication.ToMailInmailPreview();

    }
    @Then("I enter confirm button")
    public void i_enter_confirm_button() {
        steNewApplication.ConfirmButtonInMailPreview();

    }
}
