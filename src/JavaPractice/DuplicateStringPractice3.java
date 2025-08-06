package JavaPractice;

import java.util.HashMap;

public class DuplicateStringPractice3 {

	public static void main(String[] args) {
		String s = "wiproishiring";
		char[] strArray = s.toCharArray();
		HashMap<Character,Integer> hash_map = new HashMap();
		for(char c :strArray)
		{
			
		
		if(hash_map.containsKey(c))
		{
			hash_map.put(c, hash_map.get(c)+1);
		}
		else
		{
			hash_map.put(c,1);
		}
		}
		System.out.println(hash_map);

	}

}
