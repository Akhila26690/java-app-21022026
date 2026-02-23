package com.codegnan.javaapp21022026.program;


public class MainProgram1 {
	public static void main(String[] args) {
		StringBuilder str1 = new StringBuilder("Akhila");
		System.out.println(str1);
		System.out.println(str1.reverse());
		System.out.println(str1);
		System.out.println(str1.append("Kothapally"));
		System.out.println(str1);
		
		System.out.println();
		
		StringBuffer str2 = new StringBuffer("Akhila");
		System.out.println(str2);
		System.out.println(str2.reverse());
		System.out.println(str2);
		System.out.println(str2.append("Akhila"));
		System.out.println(str2);
		
		String str3 = "Hello";
		System.out.println(str3);
		System.out.println(str3.toUpperCase());
		System.out.println(str3.toLowerCase());
		System.out.println(str3.replace('l','x'));
		System.out.println(str3);
	}
}

