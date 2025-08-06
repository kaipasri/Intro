package JavaPractice;

import java.util.HashMap;

public class RepitionOfLettersInString {

	public static void main(String[] args) {
		String s = "wipro is hiring";
		HashMap<Character,Integer> hash_map = new HashMap<>();
		
		for(int i=0;i<s.length();i++)
		{
			char ch = s.charAt(i);
			
			if(hash_map.containsKey(ch))
			{
				hash_map.put(ch,hash_map.get(ch)+1);
			}
			else
			{
				hash_map.put(ch,1);
			}
		}
		
		System.out.println(hash_map);
		

	}

}
