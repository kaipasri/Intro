package JavaPractice;

public class SecondLargestNum {

	public static void main(String[] args) {
		int b[] = {1,2,5,6,3,2};
		
		System.out.println("The second largest is"+getsecondLargest(b,6));

	}
	
public class Main{
		public static int getsecondLargest(int a[], int total)
		
		{
			int temp;
			for (int i=0 ; i<total;i++)
			{
				for(int j=i+1; j<total;j++)
				{
					if(a[i]>a[j])
					{
						temp=a[i];
						a[i]=a[j];
						a[j]=temp;
					}
				}
			}
			return a[total-2];
			
		}
	}

}
