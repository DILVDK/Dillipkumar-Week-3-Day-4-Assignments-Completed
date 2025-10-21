package week3.day4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LearnListMethods {

	public static void main(String[] args) {
		List<Integer> value = new ArrayList<Integer>();
		//syntax - add()
		value.add(1);
		value.add(2);
		value.add(3);
		value.add(4);
		System.out.println(value);
		value.add(5);
		System.out.println(value);
		value.add(6);
		System.out.println(value);
		
		//syntax - .addAll()
		
		value.addAll(value);
		System.out.println(value);

		
		//get()
		System.out.println("Get the value present in the index 3 : " + value.get(3));
		
		// Add all values to a list
		
		value.addAll(value);
		System.out.println(value );
		
		//remove value based on Index 
		
		System.out.println("Remove the value  of index 4 " + " " + value.remove(4));
		System.out.println(value);
		
		//Sort the List Value
		
		Collections.sort(value);
		System.out.println(value);
		
		//clear()
		
		value.clear();
		System.out.println(value);
	}
}


		
