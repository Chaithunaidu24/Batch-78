package exceptions;

public class Uncheckedexdemo1 {

	public static void main(String[] args) {
		int a=100;
		int b=0;
		try {
			System.out.println("in try");
			System.out.println(a/b);
			
		}
		catch(ArithmeticException e) {
			System.out.println("in catch");
		}
		finally {
			System.out.println("in finally");
		}
	

	}

}
