package JavaPractice;

public class AustralianTraffic implements CentralTraffic ,ContinentalTraffic {

	public static void main(String[] args) {
		
		
		CentralTraffic a = new AustralianTraffic();
		a.redStop();
		a.flashYellow();
		a.greenGo();
		
		AustralianTraffic b = new AustralianTraffic();
		b.walkOnSymbol();
		
		ContinentalTraffic c = new AustralianTraffic();
		c.goBicycle();
		

	}

	@Override
	public void greenGo() {
		System.out.println("green go implementation");
		
	}
	public void walkOnSymbol()
	{
		System.out.println("walking");
	}
	@Override
	public void redStop() {
		System.out.println("red stop implementation");
		
	}

	@Override
	public void flashYellow() {
		// TODO Auto-generated method stub
		System.out.println("flash yellow implementation");
		
	}

	@Override
	public void goBicycle() {
		System.out.println("go on bi cycle");
		
	}

}
