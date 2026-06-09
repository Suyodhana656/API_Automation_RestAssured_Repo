package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.pojo.User;
import com.qa.api.utils.JsonUtils;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetAUserWithDeserializationTest extends BaseTest{
	
private String tokenId;
	
	@BeforeClass
	public void setupToken() {
		tokenId = "899b0eb98b778687147df6a0215c5aadd41bc4527730bfa7d2e3ee5ecdc2dde2";
		ConfigManager.set("bearertoken", tokenId);
	}
	
	@Test
	public void createUserTest() {
		User user = new User(null,"SuyodhanaReddy",StringUtils.getRandomEmailId(),"male","active");
		Response response = restClient.post(BASE_URL_GOREST, GO_REST_USERS_END_POINT,user,null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.jsonPath().getString("name"),"SuyodhanaReddy");
		Assert.assertNotNull(response.jsonPath().getString("id"));
		
		String userId = response.jsonPath().getString("id");
		System.out.println("userId ----> "+userId);
		
		//Get
		Response responseGet = restClient.get(BASE_URL_GOREST, GO_REST_USERS_END_POINT+"/"+userId, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(responseGet.statusLine().contains("OK"));
		
		User userResponse = JsonUtils.deserialize(responseGet, User.class);
		Assert.assertEquals(userResponse.getName(), user.getName());
		
		
		
		
	}

}
