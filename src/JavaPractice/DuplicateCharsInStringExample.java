package JavaPractice;

import java.util.HashMap;
import java.util.Set;

public class DuplicateCharsInStringExample {
	
	static void duplicateChars(String inputString)
	{
		HashMap<Character,Integer> hah_map = new HashMap();
		
		    char[] 	strArray = inputString.toCharArray();
		    for (char c :strArray )
		    {
		    	if (hah_map.containsKey(c))
		    	{
		    		hah_map.put(c, hah_map.get(c)+1);
		    	}
		    	else
		    	{
		    		hah_map.put(c, 1);
		    	}
		    
		    }
		    
		    Set<Character> keys = hah_map.keySet();
		    for(char c : keys)
		    {
		    	if(hah_map.get(c)>1)
		    	{
		    		System.out.println(c+ "-->"+hah_map.get(c));
		    	}
		    }
		
	}
	
	

	public static void main(String[] args) {
		
		duplicateChars("rahulshettyacademy");
	}

}
