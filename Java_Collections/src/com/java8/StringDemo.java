package com.java8;

public class StringDemo {

	public final String va;
	
	public StringDemo() {
		va = "adasd";
	}



	public static void main(String[] args) {
		String str = "Java";
		System.out.println(str.hashCode());
		
		str = str + " Code";
		System.out.println(str.hashCode());
		
		
		var strBuffer = new StringBuffer();
		strBuffer.append("Buffere Used");
		System.out.println(strBuffer.hashCode());
		
		strBuffer.append(" Using New");
		System.out.println(strBuffer.hashCode());
		
	}

}
