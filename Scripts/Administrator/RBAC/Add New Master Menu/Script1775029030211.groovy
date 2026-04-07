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

WebUI.callTestCase(findTestCase('Login/TC_Login Positive_LDAP_Re-login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Administrator/RBAC/Master Menu/Page_Role Permission  API Management System/span_Administrator'))

WebUI.click(findTestObject('Administrator/RBAC/Master Menu/Page_Role Permission  API Management System/span_RBAC'))

WebUI.click(findTestObject('Administrator/RBAC/Master Menu/Page_Role Permission  API Management System/span_Master Menu'))

WebUI.delay(2)

WebUI.click(findTestObject('Administrator/RBAC/Master Menu/Add New Menu/Page_Master Menu  API Management System/i_Add Menu'))

WebUI.setText(findTestObject('Administrator/RBAC/Master Menu/Add New Menu/Page_Master Menu  API Management System/input_Menu Name_menu_name'), 
    'Testing Add Menu')

WebUI.click(findTestObject('Administrator/RBAC/Master Menu/Add New Menu/Page_Master Menu  API Management System/span_-- Select Route --'))

WebUI.setText(findTestObject('Administrator/RBAC/Master Menu/Add New Menu/Page_Master Menu  API Management System/input_select2-Route-name'), 
    'login')

WebUI.sendKeys(findTestObject('Administrator/RBAC/Master Menu/Add New Menu/Page_Master Menu  API Management System/input_select2-Route-name'), 
    Keys.chord(Keys.ENTER))

WebUI.selectOptionByLabel(findTestObject('Administrator/RBAC/Master Menu/Add New Menu/Page_Master Menu  API Management System/select- Select Icon'), 
    'mdi mdi-table', false)

WebUI.click(findTestObject('Administrator/RBAC/Master Menu/Add New Menu/Page_Master Menu  API Management System/input_Icon_showInNavbarAdd'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Administrator/RBAC/Master Menu/Add New Menu/Page_Master Menu  API Management System/input_Icon_showInNavbarAdd'), 
    FailureHandling.STOP_ON_FAILURE)

not_run: WebUI.click(findTestObject('Administrator/RBAC/Master Menu/Add New Menu/Page_Master Menu  API Management System/span_Save'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

