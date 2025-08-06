package JavaPractice;

public class BinaryToDecimalConverter {






	public static int convertToBinaryDecimal (String binary)
	{
		int decimalvalue = 0 ; 
		int base=1;
		
		for(int i=binary.length()-1;i>=0;i--)
		{
			if(binary.charAt(i)=='1')
			{
				decimalvalue=decimalvalue+base;
			}
			base*=2;
		}
		
		return decimalvalue;
	}
	
	public static void main(String[] args) {
		String num = "110110";
		int decimal = convertToBinaryDecimal(num);
		System.out.println(decimal);
		

	}
}

