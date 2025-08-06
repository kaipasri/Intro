package defaults;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushup2 {

	public static void main(String[] args) {
		
		int[] arr = {2, 4, 6 , 8 ,10};
		
		for(int i=0; i<arr.length;i++)
		{
			if(arr[i]%2 == 0)
			{
				System.out.println(arr[i]);
			}
		}
		
		ArrayList<String> a = new ArrayList();
		a.add("Java");
		a.add("Hello");
		a.add("prog");
		a.add("ram");
		System.out.println(a.get(2));
		
		System.out.println(a.contains("Hello"));
		String[] name = {"rahul" , "shetty" , "selenium"};
		List<String> nameArrayList =Arrays.asList(name);
		nameArrayList.contains("Hello");

	}

}
