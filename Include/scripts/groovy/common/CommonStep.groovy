package common

import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import cucumber.api.java.en.*

class CommonStep {
    @Given("I login successful")
    def login_successful() {
        WebUI.callTestCase(findTestCase('Test Cases/Run Common Features/Run Login Feature'), [:], FailureHandling.STOP_ON_FAILURE)
    }

    @And("I navigate to Product Property page")
    def navigate_to_product_property() {
        WebUI.callTestCase(findTestCase('Test Cases/Run Common Features/Navigate_To_Product_Property'), [:], FailureHandling.STOP_ON_FAILURE)
    }
	@And("I click on the {string} button")
	def clickOnButton(String buttonLabel) {
		WebUI.click(findTestObject("Object Repository/Button_${buttonLabel}"))
	}

	@Then("I should see {string}")
	def verifyTextDisplayed(String expectedText) {
		WebUI.verifyTextPresent(expectedText, false)
	}
}