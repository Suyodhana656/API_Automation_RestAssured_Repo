package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.User;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteUserTest extends BaseTest {
	
	@Test
	public void deleteUserTest() {
		User user = User.builder()
			 .name("Tom")
			 .email(StringUtils.getRandomEmailId())
			 .status("inactive")
			 .gender("male")
			 .build();
		
		Response responsePost = restClient.post(BASE_URL_GOREST, GO_REST_USERS_END_POINT, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(responsePost.jsonPath().getString("name"), "Tom");
		Assert.assertNotNull(responsePost.jsonPath().getString("id"));
		
		//Fetch the UserId:
		String userId = responsePost.jsonPath().getString("id");
		System.out.println("UserId====>" +userId);
		
		//2.Get: fetch the user using same userId
		Response responseGet = restClient.get(BASE_URL_GOREST, GO_REST_USERS_END_POINT+"/"+userId,null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(responseGet.statusLine().contains("OK"));
		Assert.assertEquals(responseGet.jsonPath().getString("id"), userId);
		
		//3.Delete: Delete the User using Same userId
		Response responseDelete = restClient.delete(BASE_URL_GOREST, GO_REST_USERS_END_POINT+"/"+userId,null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(responseDelete.statusLine().contains("No Content"));
		
		
		//4.Get: fetch the Deleted user using same UserId
		responseGet = restClient.get(BASE_URL_GOREST, GO_REST_USERS_END_POINT+"/"+userId,null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(responseGet.statusLine().contains("Not Found"));
		Assert.assertEquals(responseGet.statusCode(),404);
		Assert.assertEquals(responseGet.jsonPath().getString("message"), "Resource not found");
		
		
		
	}
	

}
