package defaults;

public class CoreJavaBrushup3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 = "Rahul shetty academy";
		
		String s2 = new String("welcome");
		String s3 = new String("welcome");
		
		// cut by space
		String s = "Rahul shetty academy";
		String[] splittedstring=s.split(" ");
		System.out.println(splittedstring[0]);
		System.out.println(splittedstring[1]);
		System.out.println(splittedstring[2]);
		
		//cut by shettu
		String[] splittedstrings=s.split("shetty");
		System.out.println(splittedstrings[0]);
		System.out.println(splittedstrings[1]);
		
		//to remove left and right spaces
		splittedstrings[1].trim();
		System.out.println(splittedstrings[1].trim());
		
		for(int i=s.length()-1;i>=0 ; i--)
		{
			System.out.println(s.charAt(i));
		}
		
	}

}
