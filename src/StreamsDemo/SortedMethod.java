package StreamsDemo;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class SortedMethod {
	
	public static void main(String[] args) {
		
		
		List<Integer> num= Arrays.asList(12,3,4,5,6,7,8,9);
		
	Stream<Integer> sortedValue   =    num.stream().filter(n->n%2==0).sorted();
	sortedValue.forEach(n->System.out.println(n));
		
		
		
//		System.out.println(sortedValue);
		
	}

}
