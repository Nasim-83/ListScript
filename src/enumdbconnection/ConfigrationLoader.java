package enumdbconnection;

public class ConfigrationLoader {

	
	
	
	public void loadconfig(EnumDBConnection type)
	
	{
		System.out.println("loading config file"+type.getfileName());
		
	}
	
	
	
	public static void main(String[] args) {
		
		
		ConfigrationLoader configrationLoader=new ConfigrationLoader();
		configrationLoader.loadconfig(EnumDBConnection.DATABASE_CONFIG);
		configrationLoader.loadconfig(EnumDBConnection.LOGGING_CONFIG);
	}
}
