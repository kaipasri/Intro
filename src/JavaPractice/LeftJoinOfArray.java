package JavaPractice;

public class LeftJoinOfArray {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6};
		
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		
		int first;
		int j;
		first=arr[0];
		
		for( j=0;j<arr.length-1;j++)
		{
			arr[j]=arr[j+1];
			
			
		}
		arr[j]=first;
		
		System.out.println();
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		
		
		

	}

}
