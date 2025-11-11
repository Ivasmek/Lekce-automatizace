package cz.czechitas.automation;

import org.junit.jupiter.api.Test;

final class IvuskyTest extends TestRunner {

    @Test
    void CreateCampAsTeacher () {
        browser.headerMenu.goToKindergartenAndSchoolSection();
        browser.orderSection.insertICO("1234567");
        browser.orderSection.insertOdberatel("ZŠ Bradavice");
        browser.orderSection.insertAddress("Brumbálova 1");
        browser.orderSection.insertDirector("Albus Brumbál");
        browser.orderSection.insertContactPersonName("Severus Snape");
        browser.orderSection.insertPhoneNumber("123456789");
        browser.orderSection.insertEmailAddress("Severacek@seznam.cz");
        browser.orderSection.insertTermDateStart1("10.02.2026");
        browser.orderSection.insertTermDateEnd1("15.02.2026");
        browser.orderSection.selectSuburbanCampOption();
        browser.orderSection.selectDatePartAfternoon();
        browser.orderSection.insertChildrenCountCamp(45);
        browser.orderSection.InsertChildrenAge("12-15");
        browser.orderSection.InsertTeacherNumber(3);
        browser.orderSection.clickCreateButton();

    }
}
