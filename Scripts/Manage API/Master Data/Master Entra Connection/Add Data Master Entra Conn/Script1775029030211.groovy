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

WebUI.click(findTestObject('Manage API/Master Data/Master Entra Conn/Page_Master Data  API Management System/button_Master Entra Connection'))

WebUI.delay(2)

Robot robot = new Robot()

for (int i = 0; i < 3; i++) {
    robot.keyPress(KeyEvent.VK_CONTROL)

    robot.keyPress(KeyEvent.VK_SUBTRACT)

    robot.keyRelease(KeyEvent.VK_SUBTRACT)

    robot.keyRelease(KeyEvent.VK_CONTROL)
}

WebUI.delay(2)

WebUI.selectOptionByLabel(findTestObject('Manage API/Master Data/Master Entra Conn/Add New/Page_Master Data-APIM/select-Active Directory'), 
    'PT. MMS Group Indonesia (Entra)', false)

WebUI.setText(findTestObject('Manage API/Master Data/Master Entra Conn/Add New/Page_Master Data-APIM/input_conn_name'), 
    'Entra Connection 2')

WebUI.setText(findTestObject('Manage API/Master Data/Master Entra Conn/Add New/Page_Master Data-APIM/input_conn_tenant_id'), 
    '00a9ce18-9518-45ca-a05d-7f0d0d9c59fe')

WebUI.setText(findTestObject('Manage API/Master Data/Master Entra Conn/Add New/Page_Master Data-APIM/input_conn_client_id'), 
    'f7000c22-d389-4698-a642-cf63467f0e90')

WebUI.setText(findTestObject('Manage API/Master Data/Master Entra Conn/Add New/Page_Master Data-APIM/input_conn_client_secret'), 
    '123')

WebUI.setText(findTestObject('Manage API/Master Data/Master Entra Conn/Add New/Page_Master Data-APIM/input_Redirect URI'), 
    'https://uat-rms.mmsgroup.co.id/login/microsoft/callback')

WebUI.setText(findTestObject('Manage API/Master Data/Master Entra Conn/Add New/Page_Master Data-APIM/input_Authority URL'), 
    '')

WebUI.click(findTestObject('Manage API/Master Data/Master Entra Conn/Add New/Page_Master Data-APIM/button_Simpan'), FailureHandling.STOP_ON_FAILURE)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

