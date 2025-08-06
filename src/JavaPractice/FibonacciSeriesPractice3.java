package JavaPractice;

public class FibonacciSeriesPractice3 {

	public static void main(String[] args) {
		int total=9;
		int[] num = new int[9];
		num[0]=0;
		num[1]=1;
		for(int i=2 ; i<total;i++)
		{
			num[i]=num[i-1]+num[i-2];
			
		}
		
		for(int i=0;i<total;i++)
		{
			System.out.println(num[i]);
		}

	}

}
