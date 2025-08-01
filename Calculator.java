package abstraction;

public abstract class Calculator {
	
	public abstract void addition(int n1 , int n2);
	
	public abstract void subtraction(int n1 , int n2);
	
	public abstract void multiplication(int n1 , int n2);
	
	public void devision(double n1 , double n2) {
		
		System.out.println(n1/n2);
	}

}
