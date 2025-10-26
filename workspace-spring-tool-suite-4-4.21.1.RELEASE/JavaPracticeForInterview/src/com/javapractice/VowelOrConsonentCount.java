package com.javapractice;

public class VowelOrConsonentCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//write a program to find out vowels in given string using java prerequsite => String str = "jaysingh"
		//output is : => a I ;
		String src = "jaysingh";
		String lowerCase = src.toLowerCase();
		System.out.println(lowerCase);
		for(int i =0; i<=lowerCase.length()-1; i++) {
			
	          char st = lowerCase.charAt(i);
	          if(st =='a'|| st == 'e'||st == 'i'||st == 'o'||st == 'u') {
	        	 System.out.print(st);
	          }
		}
		

	}

}
