package com.qa.api.spotify.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.manager.ConfigManager;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class SpotifyAPITest extends BaseTest{
	
	private String accessToken;
	
	@Test
	public void getOAuth2Token() {
		Response response = restClient.post(BASE_URL_OAUTH2_SPOTIFY,SPOTIFY_OAUTH2_TOKEN_ENDPOINT,ConfigManager.get("clientid_Spotify"),
				 ConfigManager.get("clientsecret_Spotify"), ConfigManager.get("granttype"), ContentType.URLENC);
		Assert.assertEquals(response.statusCode(), 200);
		
		accessToken = response.jsonPath().getString("access_token");
		System.out.println("Access_Token: "+accessToken);
	}
	
	@Test
	public void getMethod() {
		
	}

}
