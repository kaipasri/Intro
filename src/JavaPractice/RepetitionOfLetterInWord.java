package JavaPractice;

public class RepetitionOfLetterInWord {

	public static void main(String[] args) {
		String s = "artificial intelligence is booming";
		int count =0;
		
		
		for(int i=0;i<s.length();i++)
		{
			char ch = s.charAt(i);
			
			if(ch=='e')
			{
				count++;
			}
		}
		
		System.out.println(count);
		

	}

}
