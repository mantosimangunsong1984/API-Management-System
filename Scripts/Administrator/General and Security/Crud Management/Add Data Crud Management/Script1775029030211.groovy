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

WebUI.click(findTestObject('Administrator/General and Security/Crud Management/Page_System Info  API Management System/span_Crud Management'))

WebUI.delay(2)

WebUI.click(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Management  API Management System/i_Add CRUD'))

WebUI.setText(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Create  API Management System/input_Module Name_module_name'), 
    'Modul Testing')

WebUI.setText(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Create  API Management System/input_Table Name_table_name'), 
    'Table Modul Testing')

WebUI.setText(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Create  API Management System/input_Route Name_route_name'), 
    'Route Modul Testing')

WebUI.setText(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Create  API Management System/input_Model Name_model_name'), 
    'Model Modul Testing')

WebUI.setText(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Create  API Management System/input_Controller Name_controller_name'), 
    'Controller Name Modul Testing')

WebUI.selectOptionByLabel(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Create  API Management System/select_Separate Page'), 
    'Modal (in-table)', false)

WebUI.click(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Create  API Management System/input_Create_actions'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Create  API Management System/input_Read_actions'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Create  API Management System/input_Update_actions'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Create  API Management System/input_Delete_actions'), 
    FailureHandling.STOP_ON_FAILURE)

not_run: WebUI.click(findTestObject('Administrator/General and Security/Crud Management/Page_Crud Create  API Management System/button_Save CRUD'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

