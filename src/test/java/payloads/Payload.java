package payloads;


import java.time.Instant;

import com.github.javafaker.Faker;
import pojo.*;

public class Payload {
	
	private static final Faker faker=new Faker();
	
	//Product
	/*
	Product productPayload()
	{
		
		
	}*/
	
	//Activities
	
	public static Activities activityPayload() 
	{
		Integer act_id = faker.number().numberBetween(35, 99);
		String title = faker.book().title();
		String dueDate = Instant.now().toString();
		boolean status = true;
		
		return new Activities(act_id, title, dueDate, status);
	}
	
	public static Author authorPayload()
	{
		int id = faker.number().numberBetween(1, 1000);
		int idBook = faker.number().numberBetween(1, 1000);
		String firstName = faker.name().firstName();
		String lastName = faker.name().lastName();
		
		return new Author(id, idBook, firstName, lastName);
	}
	
	public static Book bookPayload()
	{
		int id = faker.number().numberBetween(1, 1000);
		String title = faker.book().title();
		String description = faker.book().publisher();
		int pageCount = faker.number().numberBetween(1, 1000);
		String excerpt = faker.book().genre();
		String publishDate = Instant.now().toString();
		
		return new Book(id, title, description, pageCount, excerpt, publishDate);

		
	}
	
	public static CoverPhoto coverPhotoPayload()
	{
		int id = faker.number().numberBetween(1, 1000);
		int idBook = faker.number().numberBetween(1, 1000);
		String url = faker.internet().url(); 
		
		return new CoverPhoto(id, idBook, url);
	}
	
	public static User userPayload()
	{
		int id = faker.number().numberBetween(1, 1000);
		String userName = faker.name().username();
		String password = "Test123";
		
		return new User(id, userName, password);
	}	
}
