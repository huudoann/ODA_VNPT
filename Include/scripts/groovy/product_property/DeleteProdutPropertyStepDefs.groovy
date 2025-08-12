package product_property

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import cucumber.api.java.en.*

class DeleteProductPropertyStepDefs {

	@And('I click on the "Delete" icon of product property {string}')
	def clickEditIconAtRow(String index) {
		TestObject editIcon = findTestObject('Object Repository/Page/Page_ProductProperty/span_ButtonDeleteProductProperty', [('index') : index.toString()])

		WebUI.waitForElementClickable(editIcon, 5)
		WebUI.click(editIcon)
	}

	@And("I confirm the delete action")
	def confirmDeleteAction() {
		TestObject confirmButton = findTestObject('Object Repository/Page/Page_ProductProperty/button_ConfirmDelete')
		WebUI.waitForElementClickable(confirmButton, 5)
		WebUI.click(confirmButton)
		WebUI.waitForPageLoad(5)
	}

	@Then("I should see {string}")
	def verifyMessage(String expectedText) {
		boolean found = false
		TestObject dynamicMsg = new TestObject("dynamicMessage")
		dynamicMsg.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS,
				"//*[normalize-space(text())='${expectedText}']")

		if (WebUI.waitForElementVisible(dynamicMsg, 2, FailureHandling.OPTIONAL)) {
			found = true
		} else {
			def elementsToCheck = [
				'Object Repository/Page/Page_ProductProperty/span_NotificationDeleteProductPropertySuccessfully',
				'Object Repository/Page/Page_ProductProperty/span_NotificationDeleteProductPropertyFailed'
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