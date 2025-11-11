package cz.czechitas.automation;

import org.openqa.selenium.support.ui.Select;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Objects;

/**
 * Public order selenium actions
 *
 * @author Jiri Koudelka
 * @since 1.0.0
 */
@ParametersAreNonnullByDefault
final class OrderAction {

    private final ElementFinder elementFinder;

    OrderAction(ElementFinder elementFinder) {
        this.elementFinder = Objects.requireNonNull(elementFinder);
    }

    void selectSuburbanCampOption() {
        var suburbanCampButton = elementFinder.findByXPath("//*[@id='nav-home-tab']");
        suburbanCampButton.click();
    }

    void selectSchoolInNatureOption() {
        var schoolInNatureButton = elementFinder.findByXPath("//*[@id='nav-profile-tab']");
        schoolInNatureButton.click();
    }

    void insertICO(String ico) {
        Objects.requireNonNull(ico);

        var icoInputBox = elementFinder.findByXPath("//*[@id='ico']");
        icoInputBox.sendKeys(ico);
        var fullAddressElement = elementFinder.findByXPath("//*[@id='address']");
        fullAddressElement.click();
    }

    void insertChildrenCountNatureSchlool(int childrenCount) {
        var natureStudentsInput = elementFinder.findByXPath("//*[@id='nature-students']");
        natureStudentsInput.sendKeys(String.valueOf(childrenCount));
    }

    void insertChildrenCountCamp(int childrenCount) {
        var natureStudentsInput = elementFinder.findByXPath("//*[@id=\"camp-students\"]");
        natureStudentsInput.sendKeys(String.valueOf(childrenCount));
    }


    void clickAddButton() {
        var addButton = elementFinder.findByXPath("/html/body/div/div/div/div/div/div[1]/a");
        addButton.click();
    }

    void  clickCreateButton() {
        var ClickButton = elementFinder.findByXPath("/html/body/div[1]/div/div/div/div/div/form/div[5]/div[1]/div[2]/input");
        ClickButton.click();
    }

    void search(String textToSearch) {
        var searchInput = elementFinder.findByXPath("//input[@type='search']");
        searchInput.clear();
        searchInput.sendKeys(textToSearch);
    }

    void insertOdberatel(String Odberatel) {
        var OdberatelInput = elementFinder.findByXPath("//*[@id=\"client\"]");
        OdberatelInput.sendKeys(Odberatel);
    }

    void insertAddress(String Adress) {
        var InputAdress = elementFinder.findByXPath("//*[@id=\"address\"]");
        InputAdress.sendKeys(Adress);
    }

    void insertDirector(String Director) {
        var InputDirector = elementFinder.findByXPath("//*[@id=\"substitute\"]");
        InputDirector.sendKeys(Director);
    }

    void insertContactPersonName(String Name){
        var InputContact = elementFinder.findByXPath("//*[@id=\"contact_name\"]");
        InputContact.sendKeys(Name);
    }

    void insertPhoneNumber(String Phone){
        var InputPhone = elementFinder.findByXPath("//*[@id=\"contact_tel\"]");
        InputPhone.sendKeys(Phone);
    }

    void insertEmailAddress(String Email){
        var InputEmail = elementFinder.findByXPath("//*[@id=\"contact_mail\"]");
        InputEmail.sendKeys(Email);
    }

    void insertTermDateStart1(String Date){
        var InputDate = elementFinder.findByXPath("//*[@id=\"start_date_1\"]");
        InputDate.sendKeys(Date);
    }

    void InsertTermDateStart2(String Date){
        var InputDate = elementFinder.findByXPath("//*[@id=\"start_date_2\"]");
        InputDate.sendKeys(Date);
    }

    void InsertTermDateStart3(String Date){
        var InputDate = elementFinder.findByXPath("//*[@id=\"start_date_3\"]");
        InputDate.sendKeys(Date);
    }

    void insertTermDateEnd1(String Date){
        var InputDate = elementFinder.findByXPath("//*[@id=\"end_date_1\"]");
        InputDate.sendKeys(Date);
    }

    void InsertChildrenAge(String Age){
        var InputNumber = elementFinder.findByXPath("//*[@id=\"camp-age\"]");
        InputNumber.sendKeys(Age);
    }

    void InsertTeacherNumber(int Number){
        var InputNumber = elementFinder.findByXPath("//*[@id=\"camp-adults\"]");
        InputNumber.sendKeys(Integer.toString(Number));
    }

    void InsertTermDateEnd2(String Date){
        var InputDate = elementFinder.findByXPath("//*[@id=\"end_date_2\"]");
        InputDate.sendKeys(Date);
    }

    void InsertTermDateEnd3(String Date){
        var InputDate = elementFinder.findByXPath("//*[@id=\"end_date_3\"]");
        InputDate.sendKeys(Date);
    }

    void selectDatePartForenoon() {
        var dayPartElement = elementFinder.findByXPath("//*[@id=\"camp-date_part\"]");
        var dayPartSelect = new Select(dayPartElement);
        dayPartSelect.selectByValue("forenoon");
    }

    void selectDatePartAfternoon(){
        var dayPartElement = elementFinder.findByXPath("//*[@id=\"camp-date_part\"]");
        var dayPartSelect = new Select(dayPartElement);
        dayPartSelect.selectByValue("afternoon");
    }



}
