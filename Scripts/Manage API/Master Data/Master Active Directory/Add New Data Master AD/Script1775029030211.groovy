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

WebUI.click(findTestObject('Manage API/Master Data/Master AD/Page_Master Data/button_Master-AD'))

WebUI.delay(2)

Robot robot = new Robot()

for (int i = 0; i < 3; i++) {
    robot.keyPress(KeyEvent.VK_CONTROL)

    robot.keyPress(KeyEvent.VK_SUBTRACT)

    robot.keyRelease(KeyEvent.VK_SUBTRACT)

    robot.keyRelease(KeyEvent.VK_CONTROL)
}

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('Manage API/Master Data/Master AD/Add Master AD/Page_Master Data  API Management System/select_Entra ID'), 
    'Entra ID', false)

WebUI.setText(findTestObject('Manage API/Master Data/Master AD/Add Master AD/Page_Master Data  API Management System/input_company_code'), 
    'MMSGI_2')

WebUI.setText(findTestObject('Manage API/Master Data/Master AD/Add Master AD/Page_Master Data  API Management System/input_company_name'), 
    'PT. MMS Group Indonesia')

WebUI.setText(findTestObject('Manage API/Master Data/Master AD/Add Master AD/Page_Master Data  API Management System/input_domain'), 
    'mmsgroup.co.id')

WebUI.setText(findTestObject('Manage API/Master Data/Master AD/Add Master AD/Page_Master Data  API Management System/input_tenant_id'), 
    '00a9ce18-9518-45ca-a05d-7f0d0d9c59fe')

WebUI.setText(findTestObject('Manage API/Master Data/Master AD/Add Master AD/Page_Master Data  API Management System/textarea_Description'), 
    'Testing Add Master AD')

WebUI.click(findTestObject('Manage API/Master Data/Master AD/Add Master AD/Page_Master Data  API Management System/input_enable-emplo-sync'))

WebUI.click(findTestObject('Manage API/Master Data/Master AD/Add Master AD/Page_Master Data  API Management System/input_enable-emplo-sync'))

WebUI.delay(2)

WebUI.click(findTestObject('Manage API/Master Data/Master AD/Add Master AD/Page_Master Data  API Management System/input_Active'))

WebUI.click(findTestObject('Manage API/Master Data/Master AD/Add Master AD/Page_Master Data  API Management System/input_Active'))

WebUI.click(findTestObject('Manage API/Master Data/Master AD/Add Master AD/Page_Master Data  API Management System/button_Simpan_AD'))

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

