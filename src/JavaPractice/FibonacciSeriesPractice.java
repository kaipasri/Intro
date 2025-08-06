package JavaPractice;

public class FibonacciSeriesPractice {

	public static void main(String[] args) {
		int[] num = new int[5];
		num[0] = 0;
		num[1] = 1;
		
		for(int i=2;i<5;i++)
		{
			num[i] = num[i-1]+num[i-2];
		}
		
		for(int i=0;i<5;i++)
		{
			System.out.println(num[i]);
		}

	}

}
