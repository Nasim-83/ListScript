package com.dbconnection;

public abstract class DatabaseConnector {
	
	//abstract represent generic database connection
	
	public abstract void connect (String url,String username,String password);
	
	public abstract void disconnect();
	public abstract void executequery(String query);
	
	}
