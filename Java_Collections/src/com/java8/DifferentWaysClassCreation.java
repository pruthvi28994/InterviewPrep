package com.java8;

public class DifferentWaysClassCreation {

	public static void main(String[] args) throws ClassNotFoundException {
		try {
			// Using Reflection In java
			Dummy obj = (Dummy) Class.forName("com.java8.Dummy").newInstance();
			obj.foo();
		} catch (Exception e) {
			e.printStackTrace();
		}

		// Using Clone
		UsingClone clone1 = new UsingClone();
		try {
			UsingClone clone2 = (UsingClone) clone1.clone();
			clone2.foo();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

class Dummy {
	public void foo() {
		System.out.println("Temp Class");
	}
}

class UsingClone implements Cloneable {

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	public void foo() {
		System.out.println("Using Clone Method");
	}
}