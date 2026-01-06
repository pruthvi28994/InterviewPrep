package com.java8;

public class ExampleDemo {

	public static void main(String[] args) {
		var a = new Check();
		a.print();
		a.defaultMethod();
		demoInterface.staticMethod();
	}

}
class Check implements demoInterface {

	@Override
	public void print() {
		System.out.println("This is Implemented Method..");
	}
	
}
abstract class demoAbstract{
	abstract void print();
}
interface demoInterface {
	void print();
	
	static void staticMethod() {
		System.out.println("This is static method");
	}
	
	default void defaultMethod() {
		System.out.println("this is default method ...");
	}
}