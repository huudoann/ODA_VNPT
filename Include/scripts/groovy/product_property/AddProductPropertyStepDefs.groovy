package product_property

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import cucumber.api.java.en.*

class AddProductPropertyStepDefs {

    static Map<String, String> fieldMap = [
        "product"         : "Object Repository/Page_ProductProperty/input__InputProductPropertyName",
        "parent product"  : "Object Repository/Page_ProductProperty/input__InputParentProductPropertyName",
        "property name"   : "Object Repository/Page_ProductProperty/input__InputProductPropertyName"
    ]

    static Map<String, String> buttonMap = [
        "add"  : "Object Repository/Page_ProductProperty/button_AddNewProductProperty",
        "save" : "Object Repository/Page_ProductProperty/button_SaveCreate"
    ]

    static Map<String, String> dropdownMap = [
        "product group" : "Object Repository/Page_ProductProperty/button_ProductGroupDropDown"
    ]

    @When("I click on the {string} button")
    def clickOnButton(String buttonLabel) {
        String key = buttonLabel.toLowerCase()
        if (!buttonMap.containsKey(key)) {
            throw new IllegalArgumentException("Unsupported button: " + buttonLabel)
        }
        WebUI.click(findTestObject(buttonMap[key]))
    }

    @And("I input {string} into the {string} field")
    def inputIntoField(String value, String fieldName) {
        String key = fieldName.toLowerCase()
        if (!fieldMap.containsKey(key)) {
            throw new IllegalArgumentException("Unsupported field: " + fieldName)
        }
        WebUI.setText(findTestObject(fieldMap[key]), value)
    }

    @And("I select {string} in the {string} dropdown")
    def selectDropdown(String option, String dropdownName) {
        String key = dropdownName.toLowerCase()
        if (!dropdownMap.containsKey(key)) {
            throw new IllegalArgumentException("Unsupported dropdown: " + dropdownName)
        }
        TestObject dropdown = findTestObject(dropdownMap[key])
        WebUI.scrollToElement(dropdown, 5)
        WebUI.waitForElementClickable(dropdown, 5)
        WebUI.click(dropdown)

        TestObject optionItem = new TestObject("dynamicOption")
        optionItem.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS,
                "//li[normalize-space(text())='${option}']")
        WebUI.waitForElementVisible(optionItem, 5)
        WebUI.click(optionItem)
    }

    @And("I leave the {string} field empty")
    def leaveFieldEmpty(String fieldName) {
        String key = fieldName.toLowerCase()
        if (!fieldMap.containsKey(key)) {
            throw new IllegalArgumentException("Unsupported field: " + fieldName)
        }
        WebUI.setText(findTestObject(fieldMap[key]), "")
    }

    @Then("I should see {string}")
    def verifyTextDisplayed(String expectedText) {
        boolean found = false

        TestObject dynamicMsg = new TestObject("dynamicMessage")
        dynamicMsg.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS,
                "//*[normalize-space(text())='${expectedText}']")
        if (WebUI.waitForElementVisible(dynamicMsg, 2, FailureHandling.OPTIONAL)) {
            found = true
        } else {
            def elementsToCheck = [
                'Object Repository/Page_ProductProperty/text_NotificationCreateSuccessfully',
                'Object Repository/Page_ProductProperty/small_ProductIsRequired',
                'Object Repository/Page_ProductProperty/small_ProductGroupIsRequired',
                'Object Repository/Page_ProductProperty/small_ParentProductIsRequired'
            ]
            for (def path : elementsToCheck) {
                TestObject to = findTestObject(path)
                if (WebUI.waitForElementVisible(to, 2, FailureHandling.OPTIONAL) &&
                WebUI.getText(to).trim().equalsIgnoreCase(expectedText)) {
                    found = true
                    break
                }
            }
        }
        WebUI.verifyEqual(found, true, FailureHandling.STOP_ON_FAILURE)
    }
}