package JavaPractice;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorPractice2 {

	public static void main(String[] args) {
	ArrayList<String> list = new ArrayList<>();
	list.add("voilet");
	list.add("Blue");
	list.add("Green");
	
	Iterator<String> rw = list.iterator();
	while(rw.hasNext())
	{
		String s1 =rw.next();
		if(s1.equals("Blue"))
		{
			rw.remove();
		}
	}
	System.out.println(list);

	}

}
