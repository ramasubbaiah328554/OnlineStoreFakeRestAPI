package testcases;

import org.testng.annotations.Test;

import routes.Routes;
import utils.ConfigReader;
import utils.RuntimeProperty;
import pojo.Author;
import payloads.Payload;
import io.restassured.RestAssured;
import io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

public class AuthorTestCases extends BaseClass{

	@Test(priority = 1)
	public void testGetAuthors()
	{
		given()
		.when()
			.get(Routes.GET_ACTIVITIES)
		.then()
			.statusCode(200)
			.log().body();
	}
	
	@Test(priority = 1)
	public void testCreateAuthor()
	{
		Author newAuthor = new Payload().authorPayload();
				
		int authorId = given()
			.contentType(ContentType.JSON)
			.body(newAuthor)
		.when()
			.post(Routes.CREATE_AUTHORS)
		.then()
			.statusCode(200)
			.log().body()
			.extract().jsonPath().get("id");

		RuntimeProperty.set("authorId", String.valueOf("authorId"));
	}
	
	@Test
	public void testGetBookByAuthor()
	{
		int book_id = configReader.getIntProprty("book_id");
		
		given()
			.pathParam("id", book_id)
		.when()
			.get(Routes.GET_BOOK_OF_AUTHOR)
		.then()
			.statusCode(200)
			.body("idBook", everyItem(equalTo(book_id)))
			.log().body()
			.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("GetAuthorByBookID.json"));
	}
	@Test
	public void testGetAuthorByID()
	{
		int author_id = configReader.getIntProprty("author_id");
		
		given()
			.contentType(ContentType.JSON)
			.pathParam("id", author_id)
		.when()
			.get(Routes.GET_AUTHOR_BY_ID)
		.then()
			.statusCode(200)
			.body("id", equalTo(author_id))
			.log().everything(true);
	}
	@Test
	public void testUpdateAuthor()
	{
		int author_id = configReader.getIntProprty("author_id");
		int book_id = configReader.getIntProprty("book_id");
		Author updateAuthor = new Author();
		updateAuthor.setId(author_id);
		updateAuthor.setIdBook(book_id);
		updateAuthor.setFirstName("Test");
		updateAuthor.setLastName("Test Test");
		
		given()
			.pathParam("id", author_id)
			.contentType(ContentType.JSON)
			.body(updateAuthor)
		.when()
			.put(Routes.UPDATE_AUTHOR_BY_ID)
		.then()
			.statusCode(200)
			.body("firstName", equalTo("Test"))
			.log().body();
	}
	@Test
	public void testDeleteAuthor()
	{
		int author_id = configReader.getIntProprty("author_id");
		
		given()
			.pathParam("id", author_id)
		.when()
			.delete(Routes.DELETE_AUTHOR_BY_ID)
		.then()
			.statusCode(200);
	}
	
}
