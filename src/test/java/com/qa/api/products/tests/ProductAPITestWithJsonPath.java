package com.qa.api.products.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.utils.JsonPathValidatorUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ProductAPITestWithJsonPath extends BaseTest {
	
	@Test
	public void getProductTest() {
		Response response = restClient.get(BASE_URL_PRODUCTS, PRODUCTS_END_POINT, null, null, AuthType.NO_AUTH, ContentType.ANY);
		Assert.assertEquals(response.statusCode(), 200);
		
		List<Number> prices = JsonPathValidatorUtil.readList(response, "$[?(@.price > 50)].price");
		System.out.println(prices);
		
		List<Number> ids = JsonPathValidatorUtil.readList(response, "$[?(@.price > 50)].id");
		System.out.println(ids);
		
		List<Number> rates = JsonPathValidatorUtil.readList(response, "$[?(@.price > 50)].rating.rate");
		System.out.println(rates);
		
		List<Number> counts = JsonPathValidatorUtil.readList(response, "$[?(@.price > 50)].rating.count");
		System.out.println(counts);
		
		
	}

}
