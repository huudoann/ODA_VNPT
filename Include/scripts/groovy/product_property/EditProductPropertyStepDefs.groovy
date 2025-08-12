package product_property

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling
import cucumber.api.java.en.*

class EditProductPropertyStepDefs {

	@And('I click on the "Edit" icon of product property {string}')
	def clickEditIconAtRow(String index) {
		TestObject editIcon = findTestObject('Object Repository/Page/Page_ProductProperty/span_ButtonEditProductProperty', [('index') : index.toString()])

		WebUI.waitForElementClickable(editIcon, 5)
		WebUI.click(editIcon)
	}

	@When('I input {string} into the {string} field')
	def inputIntoField(String value, String fieldName) {
		switch (fieldName.toLowerCase()) {
			case "parent product":
				TestObject parentProductInput = findTestObject('Object Repository/Page/Page_ProductProperty/input__EditParentProductPropertyName')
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
				WebUI.click(findTestObject('Object Repository/Page/Page_ProductProperty/div_EditPropertySpecificationProductProperty'))
				break
			default:
				throw new IllegalArgumentException("Unsupported tab: " + tabName)
		}
	}

	@And('I click on the {string} button')
	def clickButton(String buttonLabel) {
		switch (buttonLabel.toLowerCase()) {
			case "save":
				String xpathTemplate = "//button[.//span[normalize-space(text())='${btnText}']]"
				String xpath = xpathTemplate.replace('${btnText}', buttonLabel)

				TestObject dynamicButton = new TestObject("dynamicButton")
				dynamicButton.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, xpath)

				WebUI.click(dynamicButton)
				break
			default:
				throw new IllegalArgumentException("Unsupported button: " + buttonLabel)
		}
	}

	@Then('I should see {string}')
	def verifyTextDisplayed(String expectedText) {
		boolean isAnyVisible = false

		def elementsToCheck = [
			'Object Repository/Page/Page_ProductProperty/span_NotificationUpdateProductPropertySuccessfully'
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