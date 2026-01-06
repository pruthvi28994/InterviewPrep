package java8;

public class ExeceptionHandlingInterview {

	public static void main(String[] args) {
		System.out.println(checkException());
		String var = "s";
		System.out.println(var.repeat(2));
		
	}

	public static Boolean checkException() {
		try {
			int n = 0;
			int num = 10/n;
			return true;
		} catch (ArithmeticException e) {
			System.out.println(" Executed Arithmetic exception");
			return false;
		}
		catch (Exception e) {
			System.out.println(" executed Global Exception");
			return false;
		}
		finally {
			System.out.println(" executed finally");
		}
	}
}
