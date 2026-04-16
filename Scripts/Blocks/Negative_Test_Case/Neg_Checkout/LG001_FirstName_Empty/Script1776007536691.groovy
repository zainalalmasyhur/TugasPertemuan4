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

WebUI.click(findTestObject('Object Repository/Basket_Page/Checkout_Btn'))

WebUI.setText(findTestObject('Object Repository/Checkout_Page/input__billing_first_name'), First_Name)

WebUI.setText(findTestObject('Object Repository/Checkout_Page/input__billing_last_name'), Last_Name)

WebUI.setText(findTestObject('Object Repository/Checkout_Page/input_Company Name_billing_company'), Company_Name)

WebUI.setText(findTestObject('Object Repository/Checkout_Page/input__billing_email'), Email)

WebUI.setText(findTestObject('Object Repository/Checkout_Page/input__billing_phone'), Phone)

WebUI.setText(findTestObject('Object Repository/Checkout_Page/input__billing_address_1'), Address1)

WebUI.setText(findTestObject('Object Repository/Checkout_Page/input__billing_address_2'), Address2)

WebUI.setText(findTestObject('Object Repository/Checkout_Page/input__billing_city'), Town)

WebUI.setText(findTestObject('Object Repository/Checkout_Page/input__billing_postcode'), ZipCode)

switch (PaymentMethod) {
    case 'Direct Bank Transfer':
        WebUI.click(findTestObject('Checkout_Page/Direct_Bank_Transfer_RadioBtn'))

        WebUI.comment('Pilih Direct Bank Transfer')

        break
    case 'Check Payments':
        WebUI.click(findTestObject('Checkout_Page/Check_Payments_RadioBtn'))

        WebUI.comment('Pilih Check Payments')

        break
    case 'Cash on Delivery':
        WebUI.click(findTestObject('Checkout_Page/Cash_on_Delivery_RadioBtn'))

        WebUI.comment('Pilih Cash on Delivery')

        break
    case 'PayPal Express Checkout':
        WebUI.click(findTestObject('Checkout_Page/PayPal_Express_Checkout'))

        WebUI.comment('Pilih PayPal')

        break
    default:
        WebUI.comment('Metode pembayaran tidak dikenali')}

WebUI.click(findTestObject('Object Repository/Checkout_Page/Order_Btn'))

WebUI.verifyElementText(findTestObject('Object Repository/Checkout_Page/li_Billing First Name is a required field'), 'Billing First Name is a required field.')

