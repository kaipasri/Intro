package JavaPractice;

public class BinaryToDecimalConverterPractice {

	public static void main(String[] args) {
		String num = "110110";
		int decimalValue = 0;
		int base = 1;
		for (int i=num.length()-1;i>=0;i--)
		{
			if(num.charAt(i)=='1')
			{
				decimalValue = decimalValue+base;
			}
			base*=2;
		}
		
		System.out.println(decimalValue);

	}

}
