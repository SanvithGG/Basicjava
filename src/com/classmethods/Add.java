package com.classmethods;

public class Add {

	public static void main(String[] args) {
		Add.call(1,2,3);
	}

	private static void call(int i, int j, int k) {
      int add= i+j+k;
	 System.out.println("Addition="+add);
	}

}
