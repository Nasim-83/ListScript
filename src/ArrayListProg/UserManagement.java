package ArrayListProg;

import java.util.ArrayList;

public class UserManagement {
	
	
	
	
	
	
	public static void main(String[] args) {
		
		
		ArrayList<String> userNames=new ArrayList<String>();
		
		//adding user
		
		userNames.add("alice");

		userNames.add("Bob");

		userNames.add("Charlice");

		userNames.add("Jhon");
		
		
		System.out.println("current User" + userNames);
		
		
		
		System.out.println("get specific index value"+userNames.get(2));
		
		userNames.remove(0);
		
		System.out.println("after removing "+ userNames);
		
		//checking if the user exist  or not
		
		
		System.out.println(userNames.contains("Jhon"));
		
		
		
	}

}
