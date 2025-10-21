package week3.day4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FindSecondLargest {

	public static void main(String[] args) {
		
		 // Step 1: Declare an array
		int a[] = {3, 2, 11, 4, 6, 7};
		
		 // Step 2: Create a List and add elements from array
		List<Integer> sec = new ArrayList<Integer>();
		
		//forEach loop
		
		for(Integer i :a) {
			sec.add(i);
		
		}System.out.println(sec);
		
	//// Step 3: Sort the List in ascending order
	Collections.sort(sec);
	
	System.out.println("The Sorted Array is :  " + sec );
	
	   // Step 4: Pick the 2nd element from the last
	int secLarg = 	sec.get(sec.size()-2);	
	
		
	//Step 5: Print the result
	System.out.println("The Second largest Number is: " + secLarg);

	}

}