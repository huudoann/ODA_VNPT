package product_property

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling
import cucumber.api.java.en.*

class EditProductPropertyStepDefs {

	@And('I click on the "Edit" icon of product property {string}')
	def clickEditIconOfProduct(String propertyID) {
		TestObject editIcon = new TestObject("dynamicEditIcon")
		editIcon.addProperty("xpath",
				com.kms.katalon.core.testobject.ConditionType.EQUALS,
				"//tr[td[text()='" + propertyID + "']]//span[contains(@class, 'edit-icon')]"
				)

		WebUI.waitForElementClickable(editIcon, 5)
		WebUI.click(editIcon)
	}

	@When('I input {string} into the {string} field')
	def inputIntoField(String value, String fieldName) {
		switch (fieldName.toLowerCase()) {
			case "parent product":
				TestObject parentProductInput = findTestObject('Object Repository/Page_ProductProperty/input__EditParentProductPropertyName')
				WebUI.clearText(parentProductInput)
				WebUI.setText(parentProductInput, value)
				break
			default:
				throw new IllegalArgumentException("Unsupported field: " + fieldName)
		}
	}

	@And('I navigate to {string} tab')
	def navigateToTab(String tabName) {
		switch (tabName.toLowerCase()) {
			case "specification":
				WebUI.click(findTestObject('Object Repository/Page_ProductProperty/div_EditPropertySpecificationProductProperty'))
				break
			default:
				throw new IllegalArgumentException("Unsupported tab: " + tabName)
		}
	}

	@And('I click on the {string} button')
	def clickButton(String buttonLabel) {
		switch (buttonLabel.toLowerCase()) {
			case "save":
				TestObject saveBtn = findTestObject('Object Repository/Page_ProductProperty/button_SaveEdit')
				WebUI.waitForElementClickable(saveBtn, 5)
				WebUI.click(saveBtn)
				WebUI.delay(1)
				break
			default:
				throw new IllegalArgumentException("Unsupported button: " + buttonLabel)
		}
	}

	@Then('I should see {string}')
	def verifyTextDisplayed(String expectedText) {
		boolean isAnyVisible = false

		def elementsToCheck = [
			'Object Repository/Page_ProductProperty/div_NotificationUpdateProductPropertySuccessfully'
		]

		for (def path : elementsToCheck) {
			TestObject to = findTestObject(path)
			if (WebUI.waitForElementVisible(to, 2, FailureHandling.OPTIONAL)) {
				isAnyVisible = true
				break
			}
		}

		WebUI.verifyEqual(isAnyVisible, true, FailureHandling.STOP_ON_FAILURE)
	}
}