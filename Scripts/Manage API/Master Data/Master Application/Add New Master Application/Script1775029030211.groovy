import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import org.openqa.selenium.edge.EdgeOptions as EdgeOptions
import org.openqa.selenium.WebDriver as WebDriver
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import java.awt.Robot as Robot
import java.awt.event.KeyEvent as KeyEvent

WebUI.callTestCase(findTestCase('Login/TC_Login Positive_LDAP_Re-login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Manage API/Master Data/API Management/Page_Home  API Management System/span_Manage API'))

WebUI.click(findTestObject('Manage API/Master Data/API Management/Page_Home  API Management System/span_Master Data'))

WebUI.click(findTestObject('Manage API/Master Data/Master Apps/Page_Master Data API/button_Master Application'))

// Kasih delay biar focus ke browser
WebUI.delay(2)

Robot robot = new Robot()

for (int i = 0; i < 3; i++) {
    robot.keyPress(KeyEvent.VK_CONTROL)

    robot.keyPress(KeyEvent.VK_SUBTRACT)

    robot.keyRelease(KeyEvent.VK_SUBTRACT)

    robot.keyRelease(KeyEvent.VK_CONTROL)
}

WebUI.selectOptionByLabel(findTestObject('Manage API/Master Data/Master Apps/Add New/Page_Master Data/Select-API Management                                                                                      API Management 1'), 
    'API Management 1', false)

WebUI.setText(findTestObject('Manage API/Master Data/Master Apps/Add New/Page_Master Data/input__application_name'), 'Risk Management System T.2')

WebUI.setText(findTestObject('Manage API/Master Data/Master Apps/Add New/Page_Master Data/input__application_code'), 'RMS2')

WebUI.setText(findTestObject('Manage API/Master Data/Master Apps/Add New/Page_Master Data/input_apps_owner_company'), 'PT MMS Group Indonesia')

WebUI.setText(findTestObject('Manage API/Master Data/Master Apps/Add New/Page_Master Data/input_Redirect URI_apps'), 'https://uat-rms.mmsgroup.co.id/login/microsoft/callback')

WebUI.setText(findTestObject('Manage API/Master Data/Master Apps/Add New/Page_Master Data/textarea_Description'), 'Testing Add New Master Apps')

WebUI.setText(findTestObject('Manage API/Master Data/Master Apps/Add New/Page_Master Data/input_apps_api_username'), 'fiman')

WebUI.setText(findTestObject('Manage API/Master Data/Master Apps/Add New/Page_Master Data/input_apps_api_password'), '123')

WebUI.setText(findTestObject('Manage API/Master Data/Master Apps/Add New/Page_Master Data/textarea_allowed_IPs'), '172.24.4.49')

WebUI.click(findTestObject('Manage API/Master Data/Master Apps/Add New/Page_Master Data/button_Simpan'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

