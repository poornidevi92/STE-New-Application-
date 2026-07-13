package com.tula.qa.application.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class STENewApplicationPage extends BasePage {

    @FindBy(css="body > div.wrapper > div > div.rgt-cnt.lg-sd-hgt > div.row.hd-tt-bg > div.col-md-8.flt-nav-links.stejuniorad > a > i")
    public WebElement AddNewApplicationButton;
    @FindBy(xpath ="//*[@id=\"ApplicationRefNo\"]")
    public WebElement ApplicationRefNo;
    @FindBy(xpath ="/html/body/div[4]/div/div[2]/form[2]/div[2]/div/div/div/div[1]/div[1]/div/div/div[2]/div[1]/div/input[8]")
    public WebElement IsOld;
    @FindBy(xpath ="/html/body/div[4]/div/div[2]/form[2]/div[2]/div/div/div/div[1]/div[1]/div/div/div[2]/div[1]/div/input[9]")
    public WebElement IsNew;
    @FindBy(xpath ="/html/body/div[4]/div/div[2]/form[2]/div[2]/div/div/div/div[1]/div[1]/div/div/div[2]/div[3]/div/input")
    public WebElement NIDNumber;
    @FindBy(xpath =".//input[@type='file' and @name='Resume']")
    public WebElement UploadResume;
    @FindBy(xpath ="//*[@id=\"TypeofappointmentId\"]")
    public WebElement TypeofappointmentSelect;
    @FindBy (xpath =".//input[@type='file' and @name='PersonImage']")
    public WebElement UploadPhoto_Employee;
    @FindBy (xpath ="//*[@id=\"ProfessionalId\"]")
    public WebElement SelectSalutationInName;
    @FindBy (xpath ="//*[@id=\"Name\"]")
    public WebElement EmployeeNameSTE;
    @FindBy(xpath ="//*[@id=\"Nameoftheguardian\"]")
    public WebElement FathersorHusbandnameField;
    @FindBy(xpath ="//*[@id=\"aadharnumber\"]")
    public WebElement AadharNumberField;
    @FindBy(xpath ="//*[@id=\"PAN\"]")
    public WebElement PANNumberField;
    @FindBy(xpath ="//*[@id=\"DateofBirth\"]")
    public WebElement DateofBirthField;
    @FindBy(xpath ="//*[@id=\"Caste\"]")
    public WebElement CasteField;
    @FindBy(xpath ="//*[@id=\"ContactNumber\"]")
    public WebElement ContactNumberField;
    @FindBy(xpath ="//*[@id=\"EmergencyContactNo\"]")
    public WebElement EmergencyContactNumberField;
    @FindBy(xpath ="//*[@id=\"singleemailid\"]")
    public WebElement EmailIDField;
    @FindBy(xpath ="//*[@id=\"PresentAddress\"]")
    public WebElement PresentAddressField;
    @FindBy(xpath="//*[@id=\"isSameasPermanentAddress\"]")
    public WebElement SameasPresentAddressCheckbox;
    @FindBy(xpath ="//*[@id=\"BloodGroup\"]")
    public WebElement BloodGroupField;
    @FindBy(xpath= "//*[@id=\"BloodGroupRH\"]")
    public WebElement BloodGroupRHField;
    @FindBy(xpath ="//*[@id=\"formSTEJuniorApp\"]/div[2]/div/div/div/div[1]/div[1]/div/div/div[9]/div[3]/div/label[1]")
    public WebElement ICSRStaffRadioButton;
    @FindBy(xpath ="//*[@id=\"formSTEJuniorApp\"]/div[2]/div/div/div/div[1]/div[1]/div/div/div[9]/div[3]/div/label[2]")
    public WebElement NonICSRStaffRadioButton;
    @FindBy(xpath ="//*[@id=\"Nationality\"]")
    public WebElement NationalityField;
    @FindBy(xpath =".//select[@id='PhysicallyChallenged']")
    public WebElement PhysicallyChallengedSelect;
    @FindBy(xpath =".//select[@id='RelatedIITMadras']")
    public WebElement RelatedIITMadrasSelect;
    @FindBy(xpath ="//*[@id=\"ApplicationReceiveDate\"]")
    public WebElement ApplicationReceiveDateField;
    @FindBy(xpath =".//input[@id='ConsolidatedPay']")
    public WebElement ConsolidatedPayRadiobutton;
    @FindBy(xpath =".//input[@id='FellowshipPay']")
    public WebElement FellowshipPayRadiobutton;
    @FindBy(xpath ="//*[@id=\"IITMPensionerCSIRStaff\"]")
    public WebElement IITMPensionerCSIRStaff;
    @FindBy(xpath ="//*[@id=\"MsPhdType\"]")
    public WebElement MsPhdTypeSelect;
    @FindBy(id="Medical")
    public WebElement medical111;
    @FindBy(xpath =".//input[@id='ProjectNumber']")
    public WebElement ProjectNumberField;
    @FindBy(xpath ="//*[@id=\"DesignationCode\"]")
    public WebElement DesignationCodeSelect;
    @FindBy(xpath ="//*[@id=\"DesignationName\"]")
    public WebElement DesignationNameSelect;
    @FindBy(xpath ="//*[@id=\"Appointmentstartdate\"]")
    public WebElement AppointmentstartdateField;
    @FindBy(xpath ="//*[@id=\"AppointmentEndDate\"]")
    public WebElement AppointmentEndDateField;
    @FindBy(xpath =".//input[@id='Salary']")
    public WebElement SalaryField;
    @FindBy(xpath ="//*[@id=\"HRA\"]")
    public WebElement HRA;
    @FindBy(xpath ="//*[@id=\"AutoFillRequstedbyPI\"]")
    public WebElement AutofillRequstedbyPI;
    @FindBy(xpath ="//*[@id=\"EmployeeWorkplace\"]")
    public WebElement EmployeeWorkplaceField;
    @FindBy(xpath =".//input[@id='PIJustificationFile_0']")
    public WebElement UploadPIJustificationFile;
    @FindBy(xpath ="//*[@id=\"PIJustificationRemarks\"]")
    public WebElement PIJustificationRemarksField;
    @FindBy(xpath ="//*[@id=\"BankAccountNo\"]")
    public WebElement BankAccountNoField;
    @FindBy(xpath ="//*[@id=\"BankName\"]")
    public WebElement BankNameField;
    @FindBy(xpath ="//*[@id=\"IFSCCode\"]")
    public WebElement IFSCCodeField;
    @FindBy(xpath =".//select[@id='qulfiAPP_0']")
    public WebElement QualificationSelect;
    @FindBy(xpath =".//select[@id='decpAPP_0']")
    public WebElement DegreeCourseSelect;
    @FindBy(xpath ="//*[@id=\"EducationDetail_0__DivisionClassObtained\"]")
    public WebElement Disciplinefield;
    @FindBy(xpath="//*[@id=\"EducationDetail_0__Institution\"]")
    public WebElement UniversityORInstitution;
    @FindBy(xpath="//*[@id=\"EducationDetail_0__YearofPassing\"]")
    public WebElement YearOfpassing;
    @FindBy(xpath="//*[@id=\"EducationDetail_0__MarkType\"]")
    public WebElement markType;
    @FindBy(xpath="//*[@id=\"ddlMarks_0\"]")
    public WebElement MarksorCGPA;
    @FindBy(xpath ="//*[@id=\"Comview\"]")
    public WebElement DegreeAttachment1;
    @FindBy(xpath="//*[@id=\"EducationDetail_0__Remarks\"]")
    public WebElement Remarks1;
    @FindBy(xpath="//*[@id=\"btnAddEducation\"]")
    public WebElement AddnewEducationButton;
    @FindBy(xpath="//*[@id=\"qulfiAPP_1\"]")
    public WebElement Qualification1;
    @FindBy(xpath="//*[@id=\"decpAPP_1\"]")
    public WebElement Course1;
    @FindBy(xpath="//*[@id=\"EducationDetail_1__DivisionClassObtained\"]")
    public WebElement Discipline1;
    @FindBy(xpath = "//*[@id=\"EducationDetail_1__Institution\"]")
    public WebElement UniversityORInstitution1;
    @FindBy(xpath="//*[@id=\"EducationDetail_1__YearofPassing\"]")
    public WebElement YearOfPassing1;
    @FindBy(xpath="//*[@id=\"EducationDetail_1__MarkType\"]")
    public WebElement MarkType1;
    @FindBy(xpath="//*[@id=\"ddlMarks_1\"]")
    public WebElement marksORCGPA1;
    @FindBy(xpath="//*[@id=\"Comview\"]")
    public WebElement DegreeCertificate1;
    @FindBy(xpath="//*[@id=\"EducationDetail_1__Remarks\"]")
    public WebElement Remarks2;
    @FindBy(xpath="//*[@id=\"isYesGateScore\"]")
    public WebElement gateScoreYes;
    @FindBy(xpath="//*[@id=\"isNoGateScore\"]")
    public WebElement gatescoreNo;
    @FindBy(xpath="//*[@id=\"expTypeid\"]")
    public WebElement SelectQualification;
    @FindBy(xpath="//*[@id=\"ExperienceDetail_0__Organisation\"]")
    public WebElement Organization;
    @FindBy(xpath="//*[@id=\"ExperienceDetail_0__DesignationautoComplete\"]")
    public WebElement Designation;
    @FindBy(xpath="//*[@id=\"txtfrmdate\"]")
    public WebElement From_Date;
    @FindBy(xpath="//*[@id=\"txttodate\"]")
    public WebElement To_Date;
    @FindBy(xpath="//*[@id=\"ExperienceDetail_0__SalaryDrawn\"]")
    public WebElement Salarydrawnpermonth;
    @FindBy(xpath="//*[@id=\"tbodyExperience\"]/tr[1]/td[7]/input[1]")
    public WebElement ExperienceCertificate1;
    @FindBy(xpath="//*[@id=\"ExperienceDetail_0__Remarks\"]")
    public WebElement ExperienceRemarks;
    @FindBy(xpath="//*[@id=\"btnAddExperience\"]")
    public WebElement AddNewExperiencebutton;
    @FindBy(xpath="//*[@id=\"expTypeid\"]")
    public WebElement SelectQualification1;
    @FindBy(xpath="//*[@id=\"ExperienceDetail_1__Organisation\"]")
    public WebElement Organisation1;
    @FindBy(xpath="//*[@id=\"ExperienceDetail_1__DesignationautoComplete\"]")
    public WebElement Designation1;
    @FindBy(xpath="//*[@id=\"txtfrmdate\"]")
    public WebElement FromDate1;
    @FindBy(xpath="//*[@id=\"txttodate\"]")
    public WebElement ToDate1;
    @FindBy(xpath="//*[@id=\"ExperienceDetail_1__SalaryDrawn\"]")
    public WebElement SalarydrawnPerMonth1;
    @FindBy(xpath="//*[@id=\"tbodyExperience\"]/tr[2]/td[7]/input[1]")
    public WebElement ExperienceCertificate2;
    @FindBy(xpath="//*[@id=\"ExperienceDetail_1__Remarks\"]")
    public WebElement ExperienceRemarks1;
    @FindBy(xpath="//*[@id=\"IsNotePI\"]")
    public WebElement NoteToPI;
    @FindBy(xpath="//*[@id=\"IsNodeviation\"]")
    public WebElement Nodeviation;
    @FindBy(xpath="//*[@id=\"IsNotetoCMAdmin\"]")
    public WebElement NotetoCMAdmin;
    @FindBy(xpath="//*[@id=\"IsNotetoDean\"]")
    public WebElement NoteToDean;
    @FindBy(xpath="//*[@id=\"nextBtn\"]")
    public WebElement SendforApprovalbutton;
    @FindBy(xpath="//*[@id=\"btnSave\"]")
    public WebElement SaveAsDraftbutton;
    @FindBy(xpath="//*[@id=\"isbtnConfirm\"]")
    public WebElement  ConfirmButtonInMailPreview;
    @FindBy(xpath="//*[@id=\"_reqToMail2\"]")
    public WebElement ToMailInmailPreview;
    @FindBy(xpath="//*[@id=\"nextBtn\"]")
    public WebElement Next;

    public void AddNewbutton(){
        AddNewApplicationButton.click();
    }
    public void ApplicationRefNumber(){
        ApplicationRefNo.sendKeys("1223232323");
    }
    public void OldEmployee(){
        IsOld.click();
    }
    public void NewEmployee(){
        IsNew.click();
    }
    public void NIDNumber(){
        NIDNumber.sendKeys("121212");
    }
    public void setUploadResume(){
        UploadResume.sendKeys("C:/Users/poornima/Downloads/ICSR.pdf");
    }
    public void TypeOfAppointment(){
//        TypeofappointmentSelect.click();
        Select AppointmentType= new Select(TypeofappointmentSelect);
        AppointmentType.selectByVisibleText("Adhoc Full time");
    }
    public void SetUploadPhoto(){
        UploadPhoto_Employee.sendKeys("C:/Users/poornima/Pictures/Screenshots/Screenshot 2025-11-07 125805.png");
    }
    public void setSelectSalutationInName(){
       Select selectSalutationInName = new Select(SelectSalutationInName);
       selectSalutationInName.selectByVisibleText("Mrs");
    }
    public void NameoftheEmployee(){
        EmployeeNameSTE.sendKeys("PoornimaSugumar");
    }
    public void FathersHusbandname(){
        FathersorHusbandnameField.sendKeys("Sugumar");
    }
    public void SetAadharNumber(){
        AadharNumberField.sendKeys("481033054988");
    }
    public void PAN(){
        PANNumberField.sendKeys("CBKPP8673D");
    }
    public void DOB() {
        DateofBirthField.click();

        // Select Month
        Select month = new Select(driver.findElement(
                By.className("ui-datepicker-month")));
        month.selectByVisibleText("July");

// Select Year
        Select year = new Select(driver.findElement(
                By.className("ui-datepicker-year")));
        year.selectByVisibleText("1992");

// Select Date
        driver.findElement(
                        By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='28']"))
                .click();
    }

    public void CasteField() {
        Select caste = new Select(CasteField);
        caste.selectByVisibleText("Others");
    }
    public void ContactNo(){
        ContactNumberField.sendKeys("7358809402");
    }
    public void EmergencyContactno(){
        EmergencyContactNumberField.sendKeys("31231312");
    }
    public void EmailId(){
        EmailIDField.sendKeys("poornidevi92@gmail.com");

    }
    public void PresentAddress(){
        PresentAddressField.sendKeys("Valsaravakkam");
    }
    public void SamePermanantAddress(){
        SameasPresentAddressCheckbox.click();
    }
    public void BloodGroup(){
        BloodGroupField.sendKeys("B");
    }
    public void BloodRH(){
        Select RH= new Select(BloodGroupRHField);
        RH.selectByVisibleText("+ve");
    }
    public void ICSRStaff(){
        ICSRStaffRadioButton.click();
    }
    public void NonICSR(){
        NonICSRStaffRadioButton.click();
    }
    public void Nationality(){
        Select Natioanality= new Select(NationalityField);
        Natioanality.selectByVisibleText("Indian");
    }
    public void PhysicallyChallenged(){
        Select physicallychallenged = new Select(PhysicallyChallengedSelect);
        physicallychallenged.selectByVisibleText("Yes");
    }
    public void RelatedToAnyEmployee() {
        Select RelatedEmployee = new Select(RelatedIITMadrasSelect);
        RelatedEmployee.selectByVisibleText("Yes");
    }
    public void ApplicationreceiveDate(){
        ApplicationReceiveDateField.click();
    }
    public void ConsolidatedPay(){
        ConsolidatedPayRadiobutton.click();
    }
    public void FellowshipPay(){
        FellowshipPayRadiobutton.click();
    }
    public void IITMPensionerORCSIRStaff(){
        Select IITMPensioner = new Select(IITMPensionerCSIRStaff);
        IITMPensioner.selectByVisibleText("IITM pensioner");
    }
    public void MSORPHd(){
        Select MsORPhd = new Select(MsPhdTypeSelect);
        MsORPhd.selectByVisibleText("M.S");
    }
    public void setProjectNumberField(){
        ProjectNumberField.sendKeys("2526");
        Select ProjectNumber= new Select(ProjectNumberField);
        ProjectNumber.selectByVisibleText("CM25260023CPCNDECNDHOC");

    }
    public void Medical(){
        Select Medical = new Select(medical111);
        Medical.selectByVisibleText(("Yes"));
    }public void DesignationCode(){
        Select DesignationCode= new Select(DesignationCodeSelect);
        DesignationCode.selectByVisibleText("JRS");
    }
    public void AppointmentStartDate(){
        AppointmentstartdateField.click();
        // Select Month
        Select month = new Select(driver.findElement(
                By.className("ui-datepicker-month")));
        month.selectByVisibleText("July");

// Select Year
        Select year = new Select(driver.findElement(
                By.className("ui-datepicker-year")));
        year.selectByVisibleText("2026");

// Select Date
        driver.findElement(
                        By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='15']"))
                .click();

    }
    public void AppointmentEndDate(){
        AppointmentEndDateField.click();
        // Select Month
        Select month = new Select(driver.findElement(
                By.className("ui-datepicker-month")));
        month.selectByVisibleText("July");

// Select Year
        Select year = new Select(driver.findElement(
                By.className("ui-datepicker-year")));
        year.selectByVisibleText("2026");

// Select Date
        driver.findElement(
                        By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='15']"))
                .click();

    }
    public void Salary(){
        SalaryField.sendKeys("50000");
    }
    public void HRA() {
        HRA.sendKeys("5000");
    }
    public void AutofillRequestedbyPI() {
        AutofillRequstedbyPI.sendKeys("Manu");
        AutofillRequstedbyPI.sendKeys(Keys.ARROW_DOWN);
        AutofillRequstedbyPI.sendKeys(Keys.ARROW_DOWN);
        AutofillRequstedbyPI.sendKeys(Keys.ARROW_DOWN);
    }
    public void EmployeeWorkplace() {
        EmployeeWorkplaceField.sendKeys("Valsaravakkam");
    }
    public void UploadPIJustificationFile() {
        UploadPIJustificationFile.sendKeys("C:/Users/poornima/Downloads/ICSR.pdf");
    }
    public void PIJustificationRemarks() {
        PIJustificationRemarksField.sendKeys("Test");
    }
    public void BankAccountNo() {
        BankAccountNoField.sendKeys("1234567890");
    }
    public void BankName() {
        BankNameField.sendKeys("SBI");
    }
    public void IFSCCode() {
        IFSCCodeField.sendKeys("SBIN0001234");
    }
    public void Qualification() {
        Select Qualification = new Select(QualificationSelect);
        Qualification.selectByVisibleText("Bachelor's degree");
    }
    public void DegreeCourse() {
        Select DegreeCourse = new Select(DegreeCourseSelect);
        DegreeCourse.selectByVisibleText("B.Tech");
    }
    public void Discipline() {
        Disciplinefield.sendKeys("Biomedical Engineering");
    }
    public void UniversityORInstitution() {
        UniversityORInstitution.sendKeys("Anna university");
    }
    public void YearOfPassing() {
        YearOfpassing.sendKeys("2025");
    }
    public void MarkType() {
        Select MarkType = new Select(markType);
        MarkType.selectByVisibleText("CGPA");
    }
    public void MarksORCGPA() {
        Select MarksORCGPA = new Select(MarksorCGPA);
        MarksORCGPA.selectByVisibleText("8.5");
    }
    public void DegreeAttachment1() {
        DegreeAttachment1.sendKeys("C:/Users/poornima/Downloads/ICSR.pdf");
    }
    public void Remarks1() {
        Remarks1.sendKeys("Test");
    }
    public void AddNewEducationButton() {
        AddnewEducationButton.click();
    }
    public void Qualification1() {
        Select Qualification11 = new Select(Qualification1);
        Qualification11.selectByVisibleText("Master's degree");
    }
    public void Course1() {
        Select Course11 = new Select(Course1);
        Course11.selectByVisibleText("M.Tech");
    }
    public void Discipline1() {
        Discipline1.sendKeys("Medical Electronics");
    }
    public void UniversityORInstitution1() {
        UniversityORInstitution1.sendKeys("Anna university");
    }
    public void YearOfPassing1() {
        YearOfPassing1.sendKeys("2016");
    }
    public void MarkType1() {
        Select MarkType11 = new Select(MarkType1);
        MarkType11.selectByVisibleText("CGPA");
    }
    public void MarksORCGPA1() {
        marksORCGPA1.sendKeys("8.5");
    }
    public void DegreeCertificate1() {
        DegreeCertificate1.sendKeys("C:/Users/poornima/Downloads/ICSR.pdf");
    }
    public void Remarks2() {
        Remarks2.sendKeys("Test");
    }
    public void GateScoreYes() {
        gateScoreYes.click();
    }
    public void GateScoreNo() {
        gatescoreNo.click();
    }
    public void SelectType() {
        Select SelectType1 = new Select(SelectQualification);
        SelectType1.selectByVisibleText("IIT");
    }
    public void Organization() {
        Organization.sendKeys("IIT Madras");
    }
    public void Designation() {
        Designation.sendKeys("Software QA Analyst");
    }
    public void FromDate() {
        From_Date.click();
        // Select Month
        Select month = new Select(driver.findElement(
                By.className("ui-datepicker-month")));
        month.selectByVisibleText("February");

// Select Year
        Select year = new Select(driver.findElement(
                By.className("ui-datepicker-year")));
        year.selectByVisibleText("2025");

// Select Date
        driver.findElement(
                        By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='24']"))
                .click();
    }
    public void ToDate() {
        To_Date.click();

        // Select Month
        Select month = new Select(driver.findElement(
                By.className("ui-datepicker-month")));
        month.selectByVisibleText("July");

// Select Year
        Select year = new Select(driver.findElement(
                By.className("ui-datepicker-year")));
        year.selectByVisibleText("2026");

// Select Date
        driver.findElement(
                        By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='30']"))
                .click();
    }
    public void SalaryDrawnPerMonth() {
        Salarydrawnpermonth.sendKeys("50000");
    }
    public void ExperienceCertificate1() {
        ExperienceCertificate1.sendKeys("C:/Users/poornima/Downloads/ICSR.pdf");
    }
    public void ExperienceRemarks() {
        ExperienceRemarks.sendKeys("Test");
    }
    public void AddNewExperienceButton() {
        AddNewExperiencebutton.click();
    }
    public void SelectType11() {
        Select SelectType11 = new Select(SelectQualification1);
        SelectType11.selectByVisibleText("IIT");
    }
    public void Organization1() {
        Organisation1.sendKeys("IIT Madras");
    }
    public void Designation1() {
        Designation1.sendKeys("Software QA Analyst");
    }
    public void FromDate1() {
        FromDate1.click();
        // Select Month
        Select month = new Select(driver.findElement(
                By.className("ui-datepicker-month")));
        month.selectByVisibleText("July");

// Select Year
        Select year = new Select(driver.findElement(
                By.className("ui-datepicker-year")));
        year.selectByVisibleText("2026");

// Select Date
        driver.findElement(
                        By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='30']"))
                .click();
    }
    public void ToDate1() {
        ToDate1.click();
        // Select Month
        Select month = new Select(driver.findElement(
                By.className("ui-datepicker-month")));
        month.selectByVisibleText("July");

// Select Year
        Select year = new Select(driver.findElement(
                By.className("ui-datepicker-year")));
        year.selectByVisibleText("2026");

// Select Date
        driver.findElement(
                        By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='30']"))
                .click();
    }
    public void SalaryDrawnPerMonth1() {
        SalarydrawnPerMonth1.sendKeys("50000");
    }
    public void ExperienceCertificate2() {
        ExperienceCertificate2.sendKeys("C:/Users/poornima/Downloads/ICSR.pdf");
    }
    public void ExperienceRemarks1() {
        ExperienceRemarks1.sendKeys("Test");
    }
    public void NextButton() {
        Next.click();
    }
    public void NoteToPI() {
        NoteToPI.click();
    }
    public void NoDeviation() {
        Nodeviation.click();
    }
    public void NoteToCMAdmin() {
        NotetoCMAdmin.click();
    }
    public void NoteToDean() {
        NoteToDean.click();
    }
    public void SendforClarification1() {
        SendforApprovalbutton.click();
    }
    public void SaveAsDraft() {
        SaveAsDraftbutton.click();
    }

    public void ToMailInmailPreview() {
        ToMailInmailPreview.sendKeys("poornidevi92@gmail.com");
    }
    public void ConfirmButtonInMailPreview() {
        ConfirmButtonInMailPreview.click();
    }



















}
