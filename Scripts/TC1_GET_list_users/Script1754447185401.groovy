import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.ObjectRepository as OR

def response = WS.sendRequest(OR.findTestObject('APIs/GET_List_Users'))
WS.verifyResponseStatusCode(response, 200)
println "Sukses: GET List Users"
println response.getResponseBodyContent()
