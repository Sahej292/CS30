package SkillBuilders;

import java.util.ArrayList;

public class ArrayListSort {

	public static void displayArray(ArrayList <Double> array) {
		for(Double num: array) {
			System.out.println(num);
		}
	}
	
	
	public static void sortArrayListArray()
	{
		final int NUMOBJECTS = 10; 
		ArrayList<Double> DoubleArray = new ArrayList <Double>();
		
		//populate the arraylist 
		for(int i = 0; i < NUMOBJECTS; i++);
		
			DoubleArray.add(new Double(Math.random())); 
			
	}
	
	System.out.print("unsorted: ");
	ArrayListSort(DoubleArray);  
	
	System.out.println("sorted: ");
	displayArray(DoubleArray); 
	
	sorts.selectionSort(DoubleArray);
	
}
	public static void main(String[] args) {
	sortArrayListArray(); 	
	}

}
