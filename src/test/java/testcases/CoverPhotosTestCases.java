package testcases;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import payloads.Payload;
import pojo.CoverPhoto;
import routes.Routes;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CoverPhotosTestCases extends BaseClass {
	
	@Test
	public void testGetCoverPhotos()
	{
		given()
		.when()
			.get(Routes.GET_COVERPHOTOS)
		.then()
			.statusCode(200);
	}
	@Test
	public void testCreatePhoto()
	{
		CoverPhoto newCoverPhoto = Payload.coverPhotoPayload();
		
		given()
			.contentType(ContentType.JSON)
			.body(newCoverPhoto)
		.when()
			.post(Routes.CREATE_COVERPHOTOS)
		.then()	
			.statusCode(200)
			.log().body();
	}
	@Test
	public void testGetCoverPhotoByID()
	{
		int photo_id = configReader.getIntProprty("photo_id");
		
		given()
			.pathParam("id", photo_id)
		.when()
			.get(Routes.GET_COVERPHOTO_BY_ID)
		.then()
			.statusCode(200);
//			.body("id", equalTo(photo_id));		
	}
}
