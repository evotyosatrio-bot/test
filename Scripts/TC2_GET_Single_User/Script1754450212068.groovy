import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.ObjectRepository as OR
import internal.GlobalVariable as GV
import groovy.json.JsonSlurper

// Pastikan GlobalVariable.userId punya nilai
GV.userId = '2'

// Kirim request dengan parameter userId
def response = WS.sendRequest(OR.findTestObject('APIs/GET_Single_User', [('userId') : GV.userId]))

// Verifikasi response berhasil
WS.verifyResponseStatusCode(response, 200)

// Parse isi JSON
def json = new JsonSlurper().parseText(response.getResponseBodyContent())
println "Email: " + json.data.email
