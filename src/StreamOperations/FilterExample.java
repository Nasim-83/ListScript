package StreamOperations;

import java.util.Arrays;
import java.util.List;
//import java.util.stream.Collectors;


public class FilterExample {

	
	public static void main(String[] args) {
		
		
	 List<String>  names=    	Arrays.asList("Nasim","shaikh","Nabirasool","sara","Ali","Umar","irfan","shajadi");
	List<String> filterdNames=    names.stream()
			.filter(name->name.startsWith("s"))
			.toList();
	
	System.out.println(filterdNames);
	}
}
