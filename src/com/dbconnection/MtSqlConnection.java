package com.dbconnection;

public class MtSqlConnection extends DatabaseConnector  {

	//concrete implimation for mysql
	
	
	@Override
	public void connect(String url, String username, String password) {
		// actual MYSQL connection logic
		
		
		
		System.out.println("connection to mysql database......");
		
	}

	@Override
	public void disconnect() {
		System.out.println("Diconnect from mysql database....");
		
	}

	@Override
	public void executequery(String query) {
		System.out.println("executing mysql query"+query);
	}
	
	
	
	
	
	
	
	
	
	

}
