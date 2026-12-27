package utilitypack;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class Readingpropertiesfile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
FileInputStream file= new FileInputStream(System.getProperty("user.dir")+"//testdata//config.properties");


Properties propertiesobj =new Properties();
propertiesobj.load(file);


//reading data from properties file

String url=propertiesobj.getProperty("appurl");
String email=propertiesobj.getProperty("email");
String password=propertiesobj.getProperty("password");

System.out.println("properties are :"+url +email +password);
	
	//reading all the keys from properties file

//Set<String> keys= propertiesobj.stringPropertyNames();
//System.out.println(keys);
	
Set<Object> keys= propertiesobj.keySet();
System.out.println(keys);


//reading all the values from properties file

Collection<Object> values =propertiesobj.values();
System.out.println(values);
	
	
	
	
	
	}

}
