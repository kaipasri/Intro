package JavaPractice;

public class Split {

	public static void main(String[] args) {
		String s = "wipro is hiring";
		String[] s1 =s.split(" ");
		System.out.println(s1[0]);
		System.out.println(s1[1]);
		System.out.println(s1[2]);
		StringBuffer sb = new StringBuffer (s1[2]);
		System.out.println(s1[0]+" "+s1[1]+" "+sb.reverse());
	}

}
