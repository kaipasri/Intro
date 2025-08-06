package JavaPractice;

import java.util.HashMap;

public class DuplicateStringInJava {

	public static void main(String[] args) {
		String s = "Wiproishiring";
		char[] str = s.toCharArray();
		HashMap<Character,Integer> hash_map = new HashMap<>();
		for(char c :str)
		{
			
		
		if(hash_map.containsKey(c))
		{
			hash_map.put(c, hash_map.get(c)+1);
			
		}
		
		else
		{
			hash_map.put(c, 1);
		}
		}
		System.out.println(hash_map);
		

	}

}
