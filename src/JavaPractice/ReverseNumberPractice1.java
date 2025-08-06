package JavaPractice;

public class ReverseNumberPractice1 {

	public static void main(String[] args) {
		int num = 5678;
		int rev=0;
		
		for(int i=0;i<4 ; i++)
		{
			int rem = num%10;
			rev = rev*10+rem;
			num=num/10;
			
		}
		
		System.out.println(rev);

	}

}
