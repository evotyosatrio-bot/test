import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.ObjectRepository as OR
import groovy.json.JsonSlurper

// Kirim PUT request
def response = WS.sendRequest(OR.findTestObject('APIs/PUT_Update_User', [('userId') : '2']))

// Verifikasi status code
WS.verifyResponseStatusCode(response, 200)

// Print response
def json = new JsonSlurper().parseText(response.getResponseBodyContent())
println "Name: " + json.name
println "Job: " + json.job
println " Updated At: " + json.updatedAt
