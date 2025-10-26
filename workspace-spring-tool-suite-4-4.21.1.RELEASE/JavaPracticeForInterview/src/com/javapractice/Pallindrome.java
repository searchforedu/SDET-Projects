package com.javapractice;

public class Pallindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String me ="1221";
		int i = 0, j= me.length()-1;
		while(i<j) {
			if(me.charAt(i) != me.charAt(j)) {
				System.out.println("Not Pallindrome");
			}
			i++;
			j--;
		}
		System.out.println("Pallindrome");
	}

}
