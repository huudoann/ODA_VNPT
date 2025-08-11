package hooks

import cucumber.api.java.Before
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

class LoginHooks {

	@Before("@login")
	def doLoginBeforeScenario() {
		WebUI.openBrowser('https://dev-oda.vnpt.vn/#/login')
		WebUI.setText(findTestObject('Page_Root Config/input_EmailAddress'), 'oda.superadmin@vnpt.vn')
		WebUI.setEncryptedText(findTestObject('Page_Root Config/input_Password'), 'qyhaMWaTCxQ=')
		WebUI.click(findTestObject('Page_Root Config/button_LoginButton'))
		WebUI.verifyElementPresent(findTestObject('Page_Root Config/div_HomePage'), 10)
	}
}
