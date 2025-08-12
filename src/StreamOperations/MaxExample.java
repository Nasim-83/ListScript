package StreamOperations;

import java.util.Arrays;
import java.util.List;
//import java.util.stream.Collector;
//import java.util.stream.Collectors;

public class MaxExample {
	
	
	public static void main(String[] args) {
		
		 List<Integer> numbers=      Arrays.asList(2,3,4,5,6,7);
		 
		List<Integer>   squredNumbers= numbers.stream().map(n->n*n).toList();
		
		System.out.println(squredNumbers);
		
		
		
	}

}
