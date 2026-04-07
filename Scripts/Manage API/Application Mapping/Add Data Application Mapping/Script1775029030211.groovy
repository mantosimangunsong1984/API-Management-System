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

WebUI.click(findTestObject('Manage API/Appication Mapping/Page_Mapping Employee Application  API Management System/span_Application Mappings'))

WebUI.delay(2)

WebUI.click(findTestObject('Manage API/Appication Mapping/Add New/Page_Mapping Employee Application  API Management System/button_Reset'))

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('Manage API/Appication Mapping/Add New/Page_Mapping Employee Application  API Management System/select_Application'), 
    'Email Broadcast (EBR)', false)

WebUI.selectOptionByLabel(findTestObject('Manage API/Appication Mapping/Add New/Page_Mapping Employee Application  API Management System/select_Active Directory'), 
    'PT. MMS Group Indonesia - On Premise', false)

WebUI.selectOptionByLabel(findTestObject('Manage API/Appication Mapping/Add New/Page_Mapping Employee Application  API Management System/select_mode-assign-employee'), 
    'Berdasarkan PT', false)

WebUI.click(findTestObject('Manage API/Appication Mapping/Page_Mapping Employee Application  API Management System/div_Pilih PT'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Manage API/Appication Mapping/Page_Mapping Employee Application  API Management System/li_PT. MMS Group Indonesia'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Manage API/Appication Mapping/Add New/Page_Mapping Employee Application  API Management System/input_Active'))

WebUI.delay(5)

WebUI.click(findTestObject('Manage API/Appication Mapping/Add New/Page_Mapping Employee Application  API Management System/button_Simpan'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

