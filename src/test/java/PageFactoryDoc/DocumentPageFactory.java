package PageFactoryDoc;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseClassPackageDo.BaseClassDoc;

public class DocumentPageFactory extends BaseClassDoc {

	public DocumentPageFactory() {
		PageFactory.initElements(driver, this);

	}

	@FindBy(name = "username")
	public WebElement username;

	@FindBy(name = "password")
	public WebElement password;

	@FindBy(xpath = "//*[@type='submit']")
	public WebElement submitbutton;

	@FindBy(xpath = "//*[text()='Show data']")
	public WebElement showData;

	@FindBy(xpath = "//*[@class='wait-button']")
	public WebElement waitButton;

	@FindBy(xpath = "//*[text()=' Get Details ']")
	public WebElement GetDetails;

	@FindBy(xpath = "//*[@formcontrolname='passportType']")
	public WebElement passporttype;

	@FindBy(xpath = "//*[text()=' ORDINARY - 36 PAGES ']")
	public WebElement page36;

	@FindBy(xpath = "//*[@placeholder='Surname']")
	public WebElement surName;

	@FindBy(xpath = "//*[text()='Other Names/Given Names']")
	public WebElement givenName;

	@FindBy(xpath = "//*[text()='Gender']")
	public WebElement gender;

	@FindBy(xpath = "//*[text()=' MALE ']")
	public WebElement Gendermale;

	@FindBy(xpath = "//*[text()='National Id']")
	public WebElement NationalId;

	@FindBy(xpath = "//*[text()='Nationality']")
	public WebElement NationalIdName;

	@FindBy(xpath = "//*[text()=' MALAWIAN ']")
	public WebElement Nationality;

	@FindBy(xpath = "(//*[@class='mat-mdc-button-touch-target'])[2]")
	public WebElement dateofbirthicon;

	@FindBy(xpath = "(//*[text()='SEP 2025'])[1]")
	public WebElement selectyear;

	@FindBy(xpath = "(//*[@type='button'])[6]")
	public WebElement datekey;// <

	@FindBy(xpath = "//*[text()=' 1998 ']")
	public WebElement year1998;

	@FindBy(xpath = "//*[text()=' MAY ']")
	public WebElement month;

	@FindBy(xpath = "//*[text()=' 18 ']")
	public WebElement date;

	@FindBy(xpath = "//*[@placeholder='Mobile No.']")
	public WebElement mobileNo;

	@FindBy(xpath = "//*[text()='Birth Country']")
	public WebElement birthCountryName;

	@FindBy(xpath = "//*[text()=' MALAWI ']")
	public WebElement birthCountry;

	@FindBy(xpath = "//*[@formcontrolname='placeOfBirth']")
	public WebElement placeOfBirth;

	@FindBy(xpath = "(//*[text()='Country'])[1]")
	public WebElement placeOfBirthName;

	@FindBy(xpath = "//*[text()=' MALAWI ']")
	public WebElement country;

	@FindBy(xpath = "(//*[@type='text'])[14]")
	public WebElement address;

	@FindBy(xpath = "//*[@type='checkbox']")
	public WebElement checkbox;

	@FindBy(xpath = "//*[text()=' Save & Next ']")
	public WebElement SaveNextbutton;

}
