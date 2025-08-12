package common

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import cucumber.api.java.en.*

class LoginSteps {

	@Given("I open the browser and navigate to the login page")
	def openLoginPage() {
		WebUI.openBrowser('')
		WebUI.navigateToUrl('https://dev-oda.vnpt.vn/#/login')
	}

	@When("I input username {string} and password {string}")
	def inputCredentials(String username, String password) {
		WebUI.setText(findTestObject('Object Repository/Page/Page_MainPage/input_EmailAddress'), username)
		WebUI.setEncryptedText(findTestObject('Object Repository/Page/Page_MainPage/input_Password'), password)
	}

	@And("I click the login button")
	def clickLoginButton() {
		WebUI.click(findTestObject('Object Repository/Page/Page_MainPage/button_LoginButton'))
	}

	@Then("I should be redirected to the homepage")
	def verifyHomePage() {
		WebUI.verifyElementPresent(findTestObject('Object Repository/Page/Page_MainPage/div_HomePage'), 10)
	}
}
