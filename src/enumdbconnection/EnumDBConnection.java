package enumdbconnection;
public enum EnumDBConnection {
	
	DATABASE_CONFIG("database config file"),
	API_CONFIG("api config file"),
	LOGGING_CONFIG("logging config file");
	

	private final String fileName;
	private EnumDBConnection(String filename) {
		this.fileName=filename;
		
//		System.out.println("this is parameterized constructor");
	}
	
	
	
	public String getfileName()
	{
		return fileName;
	}
}
