package com.api.framework.client;

import com.api.framework.base.BaseTest;

import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

import java.util.Arrays;
public class ApiClient{
	//get request
	public Response get(String endpoint){
		return given()
			.spec(BaseTest.requestSpec)
			.filters(Arrays.asList(
					new RequestLoggingFilter(),
					new ResponseLoggingFilter()))
			.when()
			.get(endpoint)
			.then()
			.extract()
			.response();
	}
	//post request
	public Response post(String endpoint,Object body) {
		return given()
				.spec(BaseTest.requestSpec)
				.body(body)
				.filters(Arrays.asList(
						new RequestLoggingFilter(),
						new ResponseLoggingFilter()))
				.when()
				.post(endpoint)
				.then()
				.extract()
				.response();
	}
	//put request
	public Response put(String endpoint,Object body) {
		return given()
				.spec(BaseTest.requestSpec)
				.body(body)
				.filters(Arrays.asList(
						new RequestLoggingFilter(),
						new ResponseLoggingFilter()))
				.when()
				.put(endpoint)
				.then()
				.extract()
				.response();
	}
	//delete request
	public Response delete(String endpoint) {
		return given()
				.spec(BaseTest.requestSpec)
				.filters(Arrays.asList(
						new RequestLoggingFilter(),
						new ResponseLoggingFilter()))
				.when()
				.delete(endpoint)
				.then()
				.extract()
				.response();
	}



}