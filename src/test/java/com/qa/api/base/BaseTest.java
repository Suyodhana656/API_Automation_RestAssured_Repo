package com.qa.api.base;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.api.client.RestClient;
import com.qa.api.manager.ConfigManager;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;

@Listeners(ChainTestListener.class)

public class BaseTest {
	
	protected RestClient restClient;
	private String tokenId;
	
	//********* API Base URL ***********//
	protected final static String BASE_URL_GOREST = "https://gorest.co.in/";
	protected final static String BASE_URL_CONTACTS = "https://thinking-tester-contact-list.herokuapp.com/";
	protected final static String BASE_URL_PRODUCTS = "https://fakestoreapi.com";
	protected final static String BASE_URL_OAUTH2_SPOTIFY = "https://accounts.spotify.com";
	
	
	
	//********** API EndPoints *************//
	protected final static String GO_REST_USERS_END_POINT = "/public/v2/users";
	protected final static String CONTACTS_LOGIN_END_POINT = "/users/login";
	protected final static String CONTACTS_END_POINT = "/contacts";
	protected final static String PRODUCTS_END_POINT = "/products";
	protected final static String  SPOTIFY_OAUTH2_TOKEN_ENDPOINT = "/api/token";
	protected final static String  SPOTIFY_CURRENT_USERS_PROFILE_TOKEN_ENDPOINT = "/v1/me";
	
	

	@BeforeSuite
	public void setUpAllureReport() {
		RestAssured.filters(new AllureRestAssured());
	}
	
	@BeforeClass
	public void setupToken() {
		tokenId = "899b0eb98b778687147df6a0215c5aadd41bc4527730bfa7d2e3ee5ecdc2dde2";
		ConfigManager.set("bearertoken", tokenId);
	}
	
	
	@BeforeTest
	public void setup() {
		restClient = new RestClient();
	}

}
