package com.java8features;

public class ReverseaString {
@FunctionalInterface
interface Reverse{
	String reverseString(String str);
}
	public static void main(String[] args) {
		Reverse r=(str)->{
			String rev="";
			for(int i=str.length()-1;i>=0;i--) {
				rev=rev+str.charAt(i);
			}
			return rev;
		};
		String res=r.reverseString("prashanth");
		System.out.println(res);
	}

}
