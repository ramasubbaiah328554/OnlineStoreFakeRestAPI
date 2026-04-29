package testcases;

import pojo.Activities;
//import pojo.Product;
import routes.Routes;
import utils.ConfigReader;
import utils.PropertyUtil;
import utils.RuntimeProperty;
import payloads.Payload;

import org.testng.annotations.Test;
import org.testng.internal.PropertyUtils;

import io.qameta.allure.util.PropertiesUtils;
import io.restassured.RestAssured;
import io.restassured.RestAssured.*;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

import java.util.List;


import org.apache.log4j.Logger;

public class ActivityTestCases extends BaseClass{
	
	//Test for getting all Activities


	 private static final Logger log = Logger.getLogger(ActivityTestCases.class);

	
	@Test(priority = 1)
	public void testGetAllActivities()
	{
		log.info("Starting createActivity test");
		log.info("alling Get All activities API");
		given()
		.when()
			.get(Routes.GET_ACTIVITIES)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.log().body();
	}
	
	@Test
	public void testCreateActivity()
	{
		Activities newActivity = Payload.activityPayload();
		
		System.out.println(newActivity.getId());
		
		int activityId = given()
			.contentType(ContentType.JSON)
			.body(newActivity)
			.log().body()
		.when()
			.post(Routes.CREATE_ACTIVITES)
		.then()
			.log().body()
			.statusCode(200)
			.body("id", notNullValue())
			.body("title", equalTo(newActivity.getTitle()))
			.extract().path("id");
		
		RuntimeProperty.set("activity.id", String.valueOf(activityId));
	}
	
	@Test(priority = 2, dependsOnMethods = {"testCreateActivity"})
	public void testGetActivityByID()
	{
		int activity_id = configReader.getIntProprty("act_id");
		
		//String act_id = RuntimeProperty.get("activity.id");
		
		given()
			.pathParam("id", activity_id)
		.when()
			.get(Routes.GET_ACTIVITY_BY_ID)
		.then()
			.statusCode(200)
			.log().body();
	}
	@Test(priority = 2, dependsOnMethods = {"testCreateActivity", "testGetActivityByID"})
	public void testUpdateActivityByID()
	{
		int activity_id = configReader.getIntProprty("act_id");
		Activities newActivity = Payload.activityPayload();
		
		given()
			.pathParam("id", activity_id)
		.when()
			.get(Routes.UPDATE_ACTIVITY)
		.then()
			.statusCode(200)
			.log().body();
	}
	
	@Test(priority = 2, dependsOnMethods = {"testCreateActivity", "testGetActivityByID", "testUpdateActivityByID"})
	public void testDeleteActivityByID()
	{
		int activity_id = configReader.getIntProprty("act_id");
		
		given()
			.pathParam("id", activity_id)
		.when()
			.get(Routes.DELETE_ACTIVITY)
		.then()
			.statusCode(200)
			.log().body();
	}


}