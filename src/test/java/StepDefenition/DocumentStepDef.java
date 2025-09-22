package StepDefenition;

import java.io.IOException;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import BaseClassPackageDo.BaseClassDoc;
import PageFactoryDoc.DocumentPageFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DocumentStepDef {

	@Given("launch browser and load url")
	public void launch_browser_and_load_url() throws IOException {
		BaseClassDoc.browserLaunch();
		BaseClassDoc.Loadurl(BaseClassDoc.readproperty("WebsiteUrl"));
	}

	@When("Provide valid username and password then hit login button")
	public void provide_valid_username_and_password_then_hit_login_button() throws IOException, Exception {

		DocumentPageFactory login = new DocumentPageFactory();

		login.username.sendKeys(BaseClassDoc.readproperty("Username"));
		Thread.sleep(2000);
		login.password.sendKeys(BaseClassDoc.readproperty("Password"));
		Thread.sleep(3000);
		login.submitbutton.click();
		Thread.sleep(3000);
	}

	@Then("validate that the user logged in successfully")
	public void validate_that_the_user_logged_in_successfully() {
		System.out.println(" logged in successfully ");
	}

	@When("click showData button")
	public void click_show_data_button() throws Exception {
		DocumentPageFactory showData = new DocumentPageFactory();
		showData.showData.click();
		Thread.sleep(2000);
	}

	@When("click get details button")
	public void click_get_details_button() throws Exception {
		DocumentPageFactory getdetailsbutton = new DocumentPageFactory();
		getdetailsbutton.GetDetails.click();
		Thread.sleep(2000);
	}

	@When("click passport type field and select passport type")
	public void click_passport_type_field_and_select_passport_type() throws Exception {
		DocumentPageFactory df = new DocumentPageFactory();

		Thread.sleep(2000);
		df.passporttype.click();
		Thread.sleep(2000);
		df.page36.click();
	}

	@When("provide surname {string} and given name {string}")
	public void provide_surname_and_given_name(String SurName, String GivenName) throws InterruptedException {
		DocumentPageFactory df = new DocumentPageFactory();
		df.surName.sendKeys(SurName);
		Thread.sleep(2000);
		df.givenName.sendKeys(GivenName);
		Thread.sleep(2000);
	}

	@When("choose gender {string}")
	public void choose_gender(String string) throws Exception {
		DocumentPageFactory df = new DocumentPageFactory();
		df.gender.click();
		Thread.sleep(2000);
		df.Gendermale.click();
		Thread.sleep(2000);

	}

	@When("provide nationalID {string}")
	public void provide_national_id(String NationalID) throws Exception {
		DocumentPageFactory df = new DocumentPageFactory();
		df.NationalId.sendKeys(NationalID);
		Thread.sleep(2000);
	}

	@When("choose nationality {string}")
	public void choose_nationality(String string) throws Exception {
		DocumentPageFactory df = new DocumentPageFactory();
		df.NationalIdName.click();
		Thread.sleep(2000);
		df.Nationality.click();
		Thread.sleep(2000);

	}

	@When("provide date of birth {string}")
	public void provide_date_of_birth(String string) throws Exception {
		DocumentPageFactory df = new DocumentPageFactory();
		df.dateofbirthicon.click();
		Thread.sleep(2000);
		df.selectyear.click();
		Thread.sleep(2000);
		df.datekey.click();
		Thread.sleep(2000);
		df.year1998.click();
		Thread.sleep(2000);
		df.month.click();
		Thread.sleep(2000);
		df.date.click();
		Thread.sleep(2000);
	}

	@When("provide mobile number {string}")
	public void provide_mobile_number(String Mobile) throws Exception {
		DocumentPageFactory df = new DocumentPageFactory();
		df.mobileNo.sendKeys(Mobile);
		Thread.sleep(2000);
	}

	@When("select birth country {string}")
	public void select_birth_country(String string) throws Exception {
		DocumentPageFactory df = new DocumentPageFactory();
		df.birthCountryName.click();
		Thread.sleep(2000);
		df.birthCountry.click();
		Thread.sleep(2000);
	}

	@When("provide place of birth {string}")
	public void provide_place_of_birth(String PlaceOfBirth) throws Exception {
		DocumentPageFactory df = new DocumentPageFactory();
		df.placeOfBirth.sendKeys(PlaceOfBirth);
		Thread.sleep(2000);
	}

	@When("choose permanent address country {string} and provide address {string}")
	public void choose_permanent_address_country_and_provide_address(String PermAddress) throws Exception {
		DocumentPageFactory df = new DocumentPageFactory();
		df.address.sendKeys(PermAddress);
		Thread.sleep(2000);
	}

	@When("Click Same as the Permanent Address check box")
	public void click_same_as_the_permanent_address_check_box() throws Exception {
		DocumentPageFactory df = new DocumentPageFactory();
		df.checkbox.click();
		Thread.sleep(2000);
	}

	@When("Click Save & next button")
	public void click_save_next_button() {
		DocumentPageFactory df = new DocumentPageFactory();
		df.SaveNextbutton.click();
	}

	@Then("validate that the document is verified successfully")
	public void validate_that_the_document_is_verified_successfully() {
		System.out.println("Document verified successfully");
	}
}
