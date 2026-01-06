package WorkSpace;

public class Demo1 {
	static {
		System.out.println("this is static block");
	}
	
	{
		System.out.println("This is instance Block");
	}
	
	public static void main(String[] args) {
		Demo1 ex = new Demo1();
	}
}
