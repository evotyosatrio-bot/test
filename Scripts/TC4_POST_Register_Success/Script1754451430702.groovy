import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.ObjectRepository as OR
import groovy.json.JsonSlurper

// Pakai email yang memang valid
String email = 'eve.holt@reqres.in'

// Kirim request POST register
def postResponse = WS.sendRequest(OR.findTestObject('APIs/POST_Register_Success', [('email') : email]))

// Verifikasi response sukses
WS.verifyResponseStatusCode(postResponse, 200)

// Cetak token dari response
def json = new JsonSlurper().parseText(postResponse.getResponseBodyContent())
println "✅ Token diterima: " + json.token
