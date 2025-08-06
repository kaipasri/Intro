package JavaPractice;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorPractice {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();
		
		list.add("Voilet");
		list.add("blue");
		list.add("green");
		
		Iterator<String> iter = list.iterator();
		while(iter.hasNext())
		{
			String s1 = iter.next();
			System.out.println(s1);
			
			if(s1.equals("blue"))
			{
				iter.remove();
			}
		}
		System.out.println(list);
		

	}

}
