package StreamOperations;

//import java.rmi.server.Operation;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ReduceExamp {
	
	public static void main(String[] args) {
	List<Integer> numbers=	Arrays.asList(1,2,3,4,5,6);
		
	
Optional<Integer>sum=    numbers.stream().reduce(Integer::sum);
sum.ifPresent(s->System.out.println("sum id "+sum));

		
		
	
	}

}
