package JavaPractice;

public class SwapOfStrings {

	class Main {
	    public static void main(String[] args) {
	        System.out.println("Try programiz.pro");
	        
	        String str1 = "Sri";
	        String str2="Harsha";
	        
	        str1 = str1+str2;
	        
	        System.out.println(str1);
	        str2 = str1.substring(0,str1.length()-str2.length());
	        
	        str1 = str1.substring(str2.length());
	        
	        System.out.println(str1);
	        System.out.println(str2);
	    }
	}
}
