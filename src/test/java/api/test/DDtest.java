package api.test;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.Userendpoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDtest {

    // List to store usernames returned by API
    private static List<String> createdUsers = new ArrayList<>();

    @Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void testPostUser(String userid, String username, String firstname, String lastname, String email, String password, String ph) {

        // Create user payload
        User userpayload = new User();
        userpayload.setId(Integer.parseInt(userid));
        userpayload.setUsername(username);
        userpayload.setFirstName(firstname);
        userpayload.setLastName(lastname);
        userpayload.setEmail(email);
        userpayload.setPassword(password);
        userpayload.setPhone(ph);

        // Send POST request to create user with relaxed HTTPS validation
        Response response = Userendpoints.createUser(userpayload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200, "User creation failed for: " + username);

        // Store actual username returned by API for deletion
       
        createdUsers.add(username);
    }

    @Test(priority = 2)
    public void deleteUser() throws InterruptedException {
    	Thread.sleep(500);

    	for (String username : createdUsers) {
    	    int retry = 0;
    	    Response response;
    	    do {
    	        response = Userendpoints.deleteUser(username);
    	        if (response.getStatusCode() == 200) break;
    	        Thread.sleep(500);
    	        retry++;
    	    } while (retry < 5);
    	    Assert.assertEquals(response.getStatusCode(), 200, "Failed to delete user: " + username);
    	}
    }
}
