package JavaPractice;

public class SumDigitsExample {

	public static void   main(String[] args) {
		
		System.out.println(sumofDigits());

	}
	
	public static int sumofDigits()
	{
		int num = 549;
		int sum = 0 ;
		
		while(num!=0)
		{
			int rem = num%10;
			sum = sum + rem;
			num = num/10;
			
		}
		return sum;
	}

}
