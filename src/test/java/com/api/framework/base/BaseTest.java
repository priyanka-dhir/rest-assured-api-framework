package com.api.framework.base;

import org.junit.jupiter.api.BeforeAll;

import com.api.framework.spec.RequestSpecFactory;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
public class BaseTest{
	public static RequestSpecification requestSpec;
	@BeforeAll
	public static void init() {
		requestSpec = RequestSpecFactory.getBaseSpec();
	}
}