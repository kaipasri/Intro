package JavaPractice;

public class PalindromePractice {

	public static void main(String[] args) {
		String str = "palindrome";
		
//		char[] c = str.toCharArray();
		String  r = "";
		
		
		for(int i=str.length()-1;i>=0;i--)
		{
			char c = str.charAt(i);
			System.out.println(c);
			r=r+c;
		}
		
		System.out.println(r);

	}

}
