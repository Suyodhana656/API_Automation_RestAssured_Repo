package com.qa.api.client;

import java.io.File;
import java.util.Map;

import com.qa.api.constants.AuthType;
import com.qa.api.exceptions.APIException;
import com.qa.api.manager.ConfigManager;

import static io.restassured.RestAssured.expect;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import static org.hamcrest.Matchers.*;

public class RestClient {
	
	//Defining Response Specifications
	
	private ResponseSpecification responseSpec200 = expect().statusCode(200);
	private ResponseSpecification responseSpec201 = expect().statusCode(201);
	private ResponseSpecification responseSpec204 = expect().statusCode(204);
	private ResponseSpecification responseSpec400 = expect().statusCode(400);
	private ResponseSpecification responseSpec404 = expect().statusCode(404);
	private ResponseSpecification responseSpec200or201 = expect().statusCode(anyOf(equalTo(200),equalTo(201)));
	private ResponseSpecification responseSpec200or404 = expect().statusCode(anyOf(equalTo(200),equalTo(404)));
	
	
	private RequestSpecification setupRequest(String baseUrl, AuthType authType, ContentType contentType) {
		
		RequestSpecification request =  RestAssured.given().log().all()
						.baseUri(baseUrl)
						.contentType(contentType)
						.accept(contentType);
		
		switch (authType) {
		case BEARER_TOKEN:
			request.header("Authorization","Bearer "+ ConfigManager.get("bearertoken"));
			break;
		case OAUTH2:
			request.header("Authorization","Bearer"+"Some Token");
			break;
		case BASIC_AUTH:
			request.header("Authorization","Bearer"+"Some Token");
			break;
		case API_KEY:
			request.header("Authorization","Bearer"+"Some Token");
			break;
		case NO_AUTH:
			System.out.println("Auth is not required..");
			break;
		default:
			System.out.println("This Auth is not supported....please type right AuthType");
			throw new APIException("===Invalid Auth===");			
		}
		
		return request;
		
		
	}
	
	private void applyParams(RequestSpecification request, Map<String,String>queryParams,Map<String,String>pathParams) {
		if(queryParams!=null) {
			request.queryParams(queryParams);
		}
		if(pathParams!=null) {
			request.queryParams(pathParams);
		}
	}
	
	//CRUD Methods
	
	//Get
	
	/**
	 * This method is use to call GET APIs
	 * @param baseUrl
	 * @param endpoint
	 * @param queryParams
	 * @param pathParams
	 * @param authType
	 * @param contentType
	 * @return it returns the GET API call response
	 */
	public Response get(String baseUrl,String endpoint,
			        Map<String,String>queryParams,
			        Map<String,String>pathParams,
					AuthType authType, 
					ContentType contentType) {
		
		RequestSpecification request = setupRequest(baseUrl,authType,contentType);
		applyParams(request,queryParams,pathParams);
		Response response =  request.get(endpoint).then().spec(responseSpec200or404).extract().response();
		response.prettyPrint();
		return response;
		
	}
	//post
	public <T>Response post(String baseUrl,String endpoint,T body,
			        Map<String,String>queryParams,
			        Map<String,String>pathParams,
					AuthType authType,
					ContentType contentType) {
		
		RequestSpecification request = setupRequest(baseUrl,authType,contentType);
		applyParams(request,queryParams,pathParams);
		Response response =  request.body(body).post(endpoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		return response;
		
	}
	
	public <T> Response post(String baseUrl,String endPoint,String clientId,String clientSecret,String grantType,ContentType contentType){
		
		Response response = RestAssured.given()
				 .contentType(contentType)
				 .formParam("grant_type", grantType)
				 .formParam("client_id",clientId)
				 .formParam("client_secret", clientSecret)
				 .when().post(baseUrl+endPoint);
		
		response.prettyPrint();
		
		return response;
		
	}
		
	//Overriding for File Type
	public Response post(String baseUrl,String endpoint,File file,
	        Map<String,String>queryParams,
	        Map<String,String>pathParams,
			AuthType authType,
			ContentType contentType) {

		RequestSpecification request = setupRequest(baseUrl,authType,contentType);
		applyParams(request,queryParams,pathParams);
		Response response =  request.body(file).post(endpoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		return response;

	}
	public <T>Response put(String baseUrl,String endpoint,T body,
	        Map<String,String>queryParams,
	        Map<String,String>pathParams,
			AuthType authType,
			ContentType contentType) {

		RequestSpecification request = setupRequest(baseUrl,authType,contentType);
		applyParams(request,queryParams,pathParams);
		Response response =  request.body(body).put(endpoint).then().spec(responseSpec200).extract().response();
		response.prettyPrint();
		return response;

	}
	public <T>Response patch(String baseUrl,String endpoint,T body,
	        Map<String,String>queryParams,
	        Map<String,String>pathParams,
			AuthType authType,
			ContentType contentType) {

		RequestSpecification request = setupRequest(baseUrl,authType,contentType);
		applyParams(request,queryParams,pathParams);
		Response response =  request.body(body).patch(endpoint).then().spec(responseSpec200).extract().response();
		response.prettyPrint();
		return response;
	
	}
	public Response delete(String baseUrl,String endpoint,
	        Map<String,String>queryParams,
	        Map<String,String>pathParams,
			AuthType authType,
			ContentType contentType) {

		RequestSpecification request = setupRequest(baseUrl,authType,contentType);
		applyParams(request,queryParams,pathParams);
		Response response =  request.delete(endpoint).then().spec(responseSpec204).extract().response();
		response.prettyPrint();
		return response;
	
	}
	
		
}


