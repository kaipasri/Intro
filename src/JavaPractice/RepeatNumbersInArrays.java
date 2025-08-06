package JavaPractice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RepeatNumbersInArrays {

	public static void main(String[] args) {
		int[] nums1 = {1,2,3,4,5};
		int[] nums2 = {4,5,6,7,2};
		
		Set<Integer> s1 = new HashSet<>();
		
		for(int num:nums1)
		{
			s1.add(num);
		}
		
		Set<Integer> resultSet = new HashSet<>();
		for(int num:nums2)
		{
			if(s1.contains(num))
			{
				resultSet.add(num);
			}
		}
		
		int[] resultArray = new int[resultSet.size()];
		int i=0;
		for(int num:resultSet)
		{
			resultArray[i++]=num;
		}
		
		System.out.println(Arrays.toString(resultArray));
		

	}

}
