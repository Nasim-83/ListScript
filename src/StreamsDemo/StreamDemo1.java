package StreamsDemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamDemo1 {
	
	public static void main(String[] args) {
		
		
		
		List<Integer> num= Arrays.asList(1,2,4,6,8,9,7,5);
		
		
//		List<Integer> num = new ArrayList<Integer>();
//		num.add(4);
//		num.add(6);
//		num.add(3);
		
		
		
//		Stream<Integer>    s1=  num.stream();
//		Stream<Integer> s2=   s1.filter(n->n%2==0);
//		 Stream<Integer> s3=    s2.map(n->n*2);
//		s3.forEach(n->System.out.println(n));
//		int result=   s3.reduce(0, (c,e) -> c+e);
//		System.out.println(result);
		
		
		
//		cn't use again same s1
//		s1.forEach(n->System.out.println(n));
		
		
		
		
	int result=	num.stream().filter(n->n%2==0).map(n->n*2).reduce(0,(c,e)->c+e);
	
	System.out.println(result);
		
		
		
 
		
	}

}
