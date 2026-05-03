package com.api.framework.spec;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecFactory{
	public static RequestSpecification getBaseSpec() {
		return new RequestSpecBuilder()
				.setBaseUri("https://reqres.in")
				.setContentType(ContentType.JSON)
				.addHeader("Accept","application/json")
				.build();
	}
	public static RequestSpecification getAuthSpec(String token) {
        return new RequestSpecBuilder()
                .setBaseUri("https://reqres.in")
                .setContentType(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + token)
                .build();
    }
}