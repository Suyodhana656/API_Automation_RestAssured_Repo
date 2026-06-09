package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.User;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdateUserTest extends BaseTest{
	
	@Test
	public void updateUserTest() {
		
		User user =  User.builder()
		.name("Rishi")
		.email(StringUtils.getRandomEmailId())
		.status("active")
		.gender("male")
		.build(); 
		 
			Response response = restClient.post(BASE_URL_GOREST, GO_REST_USERS_END_POINT,user,null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
			Assert.assertEquals(response.jsonPath().getString("name"),"Rishi");
			Assert.assertNotNull(response.jsonPath().getString("id"));
			
			//1. Fetch the User Id
			String userId = response.jsonPath().getString("id");
			System.out.println("User Id => "+userId);
			
			//2.Get the fetch user using the same user id
			Response responseGet = restClient.get(BASE_URL_GOREST, GO_REST_USERS_END_POINT+"/"+userId, null, null,AuthType.BEARER_TOKEN, ContentType.JSON);
			Assert.assertTrue(responseGet.statusLine().contains("OK"));
			Assert.assertEquals(responseGet.jsonPath().getString("id"), userId);
			
			//Update the user using the same userId
			user.setName("Anshu");
			user.setGender("female");
			Response responsePut = restClient.put(BASE_URL_GOREST, GO_REST_USERS_END_POINT+"/"+userId,user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
			Assert.assertTrue(responsePut.statusLine().contains("OK"));
			Assert.assertEquals(responsePut.jsonPath().getString("id"), userId);
			Assert.assertEquals(responsePut.jsonPath().getString("name"),"Anshu");
			Assert.assertEquals(responsePut.jsonPath().getString("gender"), "female");
			
			
			
		
	}
}


