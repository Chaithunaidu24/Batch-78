package exceptions;

public class Uncheckedexdemo {

	public static void main(String[] args) {
		int a = 100;
		int b = 2;
		int c = a / b;
		try {
			System.out.println("in try");
			System.out.println(c);
		}
		catch(Exception e){
			System.err.println(" in catch"); 
		}
			finally {
				System.out.println("in finally");
			}
			
		}

	}


