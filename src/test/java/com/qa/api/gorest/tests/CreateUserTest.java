package com.qa.api.gorest.tests;

import java.io.File;

import org.testng.Assert;

import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.User;
import com.qa.api.utils.StringUtils;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUserTest extends BaseTest {

	@Test
	public void createUserTest() {
		User user = new User(null, "SuyodhanaReddy", StringUtils.getRandomEmailId(), "male", "active");
		Response response = restClient.post(BASE_URL_GOREST, GO_REST_USERS_END_POINT, user, null, null,
				AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.jsonPath().getString("name"), "SuyodhanaReddy");
		Assert.assertNotNull(response.jsonPath().getString("id"));
		ChainTestListener.log("userId:----> "+response.jsonPath().getString("id"));
	}

	@Test
	public void craeteUserWithJsonFileTest() throws Exception{
		ObjectMapper mapper = new ObjectMapper();
		File userFile = new File("./src/test/resources/jsons/user.json");
		User user = mapper.readValue(userFile, User.class);
		user.setEmail(StringUtils.getRandomEmailId());		
		Response response = restClient.post(BASE_URL_GOREST, GO_REST_USERS_END_POINT, user, null, null,
				AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.jsonPath().getString("name"), "suyo");
		Assert.assertNotNull(response.jsonPath().getString("id"));
		ChainTestListener.log("userId:----> "+response.jsonPath().getString("id"));
	}

}
