package JavaPractice;

import java.util.HashMap;
import java.util.Set;

public class CountNoOfCharectersInStringPractice1 {

	public static void main(String[] args) {
		HashMap<Character,Integer> hash_map = new HashMap<>();
		String inputstring = "rahulshettyacademy";
		char[] strArray=inputstring.toCharArray();
		
		for(char c :strArray )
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
		/*Set<Character> keys=hash_map.keySet();
		for(char c:keys)
		{
			if(hash_map.get(c)>1)
			{
				System.out.println(c +"===="+hash_map.get(c));
			}
		}*/
			
		
		
	}

}
