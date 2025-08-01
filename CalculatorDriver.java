package abstraction;

public class CalculatorDriver {
	
	public static void main(String[] args) {
		
		Calculator c1 = new CalculatorImp();
		
		c1.addition(24, 242);
		
		c1.devision(24, 4);
		
		c1.subtraction(22, 44);
	}

}
