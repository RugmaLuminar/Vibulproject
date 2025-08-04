package pkg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;

public class Responsecode {

	
	String link="https://www.google.com";
	@Test
	public void test() throws URISyntaxException, Exception, IOException
	{
		URI u=new URI(link);
	HttpURLConnection con=(HttpURLConnection) u.toURL().openConnection();
	con.connect();
	int code=con.getResponseCode();
	System.out.println("responsecode="+code);
		
	}
}

