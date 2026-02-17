package com.classmethods;

public class Authenticate {

	public static void main(String[] args) {
		Authenticate.Login(1234567890,"Sanvith");

	}

	private static void Login(int usernmae, String password) 
	{
	System.out.println("username is ="+usernmae);
	System.out.println("Password is ="+password);
	}
}
