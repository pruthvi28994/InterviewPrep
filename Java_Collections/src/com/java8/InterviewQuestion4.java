package com.java8;



public class InterviewQuestion4 {

	public static void main(String[] args) {
		A a = new B();
		a.m1();
	}

}

class A {
	public final String FINAL_VALUE = "CHANGE 1";
	void m1() throws ArrayIndexOutOfBoundsException {
		System.out.println("Called A1 Object ..."+FINAL_VALUE);
	}
}

class B extends A {
	public void m1() throws IndexOutOfBoundsException {
		System.out.println("Called B2 Objects.....");
	}
	
	public void m2() {
		System.out.println("Called m2 B2 Object");
	}
}
