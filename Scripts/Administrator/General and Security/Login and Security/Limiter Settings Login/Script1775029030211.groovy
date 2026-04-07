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

WebUI.click(findTestObject('Administrator/Email/Email - Email Settings/Page_Crud Create  API Management System/span_Administrator'))

WebUI.click(findTestObject('Administrator/General and Security/General Settings/Page_User Management  API Management System/span_General  Security'))

WebUI.click(findTestObject('Administrator/General and Security/Login and Security/Page_General Settings  API Management System/span_Login  Security'))

WebUI.click(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  API Management System/span_Enable Rate Limit_Limiter Settings'))

WebUI.click(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  API Management System/span_Enable Rate Limit_Limiter Settings'))

WebUI.setText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  API Management System/input_Max Login Attempts_Limiter Settings'), 
    '5')

WebUI.setText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  API Management System/input_Max Login Attempts_Limiter Settings'), 
    '2')

WebUI.delay(2)

WebUI.setText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  API Management System/input_Block Duration-Limiter Settings'), 
    '30')

WebUI.setText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  API Management System/input_Block Duration-Limiter Settings'), 
    '60')

WebUI.delay(2)

WebUI.click(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  API Management System/span_Enable Allowed Domains'))

WebUI.click(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  API Management System/span_Enable Allowed Domains'))

WebUI.delay(2)

WebUI.setText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  API Management System/textarea_Allowed-Domain'), 
    'abcd.co.id,galau.co.id')

WebUI.setText(findTestObject('Administrator/General and Security/Login and Security/Page_Login  Security  API Management System/textarea_Allowed-Domain'), 
    'mmsgroup.co.id,mmsgi.co.id')

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

