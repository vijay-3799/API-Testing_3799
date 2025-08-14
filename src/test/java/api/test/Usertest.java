package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.Userendpoints;
import api.payload.User;
import io.restassured.response.Response;

public class Usertest {

	Faker faker;
	User userpayload;
	
	@BeforeClass
	public void setupdata()
	{
		
		
		faker=new  Faker();
		userpayload=new User();
		
		
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().emailAddress());
		userpayload.setPassword(faker.internet().password(5,10));
		userpayload.setPhone(faker.phoneNumber().cellPhone());
		userpayload.setUserStatus(0);
		
	}
	
	@Test(priority=1)
	public void testPostuser() 
	{
		
		Response response=Userendpoints.createUser(userpayload);
		
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		
	}
	
	
	@Test(priority=2)
	public void testgetuser() throws InterruptedException
	{
		Thread.sleep(500);
		Response response=Userendpoints.readUser(this.userpayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority = 3)
	public void testupdateuser() {
		
	    // Update payload
	    userpayload.setFirstName(faker.name().firstName());
	    userpayload.setLastName(faker.name().lastName());
	    userpayload.setEmail(faker.internet().emailAddress());

	    // Send PUT request
	    Response response = Userendpoints.updateUser(this.userpayload.getUsername(), userpayload);
	    response.then().log().all();
	    Assert.assertEquals(response.getStatusCode(), 200);

	}

	
	
	@Test(priority=4)
	public void testdeleteuser() {
		
		Response response=Userendpoints.deleteUser(this.userpayload.getUsername());
		Assert.assertEquals(response.getStatusCode(),200);
		
		
		
	}
	
	
	

}
