package ArrayListProg;

import java.util.ArrayList;
import java.util.Scanner;

public class DataProcessor {
	
	
	
	public static void main(String[] args) {
		
		
		
		ArrayList<Integer> number=new ArrayList<>();
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter number enter 0 to stop or exit");
		int input;
		
		do {
		input=	sc.nextInt();
		
		if(input !=0)
		{
			number.add(input);
		}
		}while(input !=0);
		
		
		System.out.println("Number entered"+ number);
		sc.close();
	}

}
