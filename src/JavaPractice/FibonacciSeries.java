package JavaPractice;

public class FibonacciSeries {

	public static void main(String[] args) {
		int[] num = new int[5];
		
		int fiblength = 5;
		
		num[0] = 0;
		num[1] = 1;
		
		for(int i=2 ; i<fiblength;i++)
		{
			num[i] = num[i-1]+num[i-2];
		}
		
		for(int i=0 ; i<fiblength ; i++)
		{
			System.out.println(num[i]);
		}

	}

}
