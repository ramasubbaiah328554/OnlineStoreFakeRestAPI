package testcases;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import payloads.Payload;
import pojo.Activities;
import routes.Routes;

public class ActivityDataDrivenJSON extends BaseClass
{
	@Test(dataProvider = "jsonDataProvider", dataProviderClass = utils.DataProviders.class)
	public void testAddActivity(Map<String, String> data)
	{
		Integer id = Integer.parseInt(data.get("id"));
		String title = data.get("title");
		String dueDate = data.get("dueDate");
		Boolean completed = Boolean.parseBoolean(data.get("completed"));
		
		//Activities newActivity = Payload.activityPayload();
		Activities newActivity = new Activities(id, title, dueDate, completed);
		
		int activityId = given()
			.contentType(ContentType.JSON)
			.body(newActivity)
			//.log().body()
		.when()
			.post(Routes.CREATE_ACTIVITES)
		.then()
			.log().body()
			.statusCode(200)
			.body("id", notNullValue())
			.body("title", equalTo(newActivity.getTitle()))
			.extract().jsonPath().getInt("id");
		
		System.out.println("Created Activity ID ====> "+activityId);
/*		
	given()
		.pathParam("id", activityId)
	.when()
		.get(Routes.DELETE_ACTIVITY)
	.then()
		.statusCode(200);
		//.log().body()
	
	System.out.println("Deleted Activity ID ====> "+activityId);
*/
	}
}
