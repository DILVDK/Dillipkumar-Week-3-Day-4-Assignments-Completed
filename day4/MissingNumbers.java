package week3.day4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MissingNumbers {

	public static void main(String[] args) {

		 // Step 1: Declare an array
		int[] array = {1, 2, 3, 4, 10, 6, 8};
		
		// Step 2: Create a List and add elements from the array
		List<Integer> numlist = new ArrayList<>();
		for(int num : array ) {
			numlist.add(num);
		}
		
		// Step 3: Sort the list in ascending order
		Collections.sort(numlist);
		
		// Step 4: Loop through the list and check for missing numbers
		 System.out.println("Missing Numbers in the Sequence are:");
		for(int i = 0; i< numlist.size()-1 ; i++ ) {
			int curr = numlist.get(i);
			int next = numlist.get(i+1);
			
			//  If there is a gap, print all the missing numbers
			if(curr+1 != next)
				for(int j=curr+1 ; j<next ; j++) {
					System.out.println(j+ " ");
			}
			
		}
	}

}