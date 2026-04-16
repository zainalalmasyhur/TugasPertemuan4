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

WebUI.comment('Open Browser')

WebUI.callTestCase(findTestCase('Blocks/Reusable_Test_Case/Open Browser'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.comment('Browser size setting')

WebUI.callTestCase(findTestCase('Blocks/Reusable_Test_Case/Browser Setting'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.comment('Add product to Basket')

WebUI.callTestCase(findTestCase('Blocks/Positve_Test_Case/Pos_View_Basket/LG001_Open_Cart_When_Item_More_Than_0'), [('Qty_Input') : Qty_Input], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.comment('Checkout')

WebUI.callTestCase(findTestCase('Blocks/Positve_Test_Case/Pos_Checkout/LG001_Checkout_Success'), [('First_Name') : First_Name
        , ('Last_Name') : Last_Name, ('Company_Name') : Company_Name, ('Email') : Email, ('Phone') : Phone, ('Address1') : Address1
        , ('Address2') : Address2, ('Town') : Town, ('ZipCode') : ZipCode, ('PaymentMethod') : PaymentMethod], FailureHandling.STOP_ON_FAILURE)

WebUI.comment('Close Browser')

WebUI.callTestCase(findTestCase('Blocks/Reusable_Test_Case/Close Browser'), [:], FailureHandling.STOP_ON_FAILURE)

