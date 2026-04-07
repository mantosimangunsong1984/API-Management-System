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

WebUI.click(findTestObject('Manage API/Master Data/API Management/Page_Home  API Management System/span_Manage API'))

WebUI.click(findTestObject('Manage API/Master Data/API Management/Page_Home  API Management System/span_Master Data'))

WebUI.click(findTestObject('Manage API/Master Data/Master Employee/Page_Master Data-APIM/button_Master Employee'))

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('Manage API/Master Data/Master Employee/Page_Master Data-APIM/Select-Sync Configuration'), 
    'PT. MMS Group Indonesia (Entra) - Config Entra', false)

WebUI.selectOptionByLabel(findTestObject('Manage API/Master Data/Master Employee/Page_Master Data-APIM/select_ Entra Connection'), 
    'Entra Connection 2', false)

WebUI.delay(2)

WebUI.click(findTestObject('Manage API/Master Data/Master Employee/Page_Master Data-APIM/input_Entra-sync_profile-pic'))

WebUI.delay(2)

WebUI.click(findTestObject('Manage API/Master Data/Master Employee/Page_Master Data-APIMS/div_PT Entra'))

WebUI.setText(findTestObject('Manage API/Master Data/Master Employee/Page_Master Data-APIMS/input_Search_PT Entra'), 'PT. MMS Group Indonesia')

WebUI.sendKeys(findTestObject('Manage API/Master Data/Master Employee/Page_Master Data-APIMS/input_Search_PT Entra'), Keys.chord(
        Keys.ENTER))

WebUI.delay(2)

WebUI.click(findTestObject('Manage API/Master Data/Master Employee/Page_Master Data  API Management System/i_Sync_Entra'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

