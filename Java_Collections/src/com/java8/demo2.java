package com.java8;

public class demo2 {

	public static void main(String[] args) {
		var c1 = new Derived();
		c1.foo();
	}

}

class Base {
	protected void foo() {
		System.out.println("Bases class Foo");
	}
}

class Derived extends Base{
	protected void foo() {
		System.out.println("Derived Class Foo");
	}
}


class Complex {
	private double re,im;
	Complex(Complex c){
		re = c.re;
		im = c.im;
	}
	@Override
	public String toString() {
		return "Complex [re=" + re + ", im=" + im + "]";
	}
	
}