package com.classmethods;

public class AllGlobalMembers {
	
	static int value =3;
	int num =45;
	void rum()
	{
		System.out.println("num static rum method");
	}
	 static void execute()
	 {
		 System.out.println("static exrecute methd");
	 }
	 public static void main(String[] args) {
		int num=3;
		System.out.println("Local variable"+num);
		System.out.println("-------------------");
		System.out.println("Global static value:"+value);
		execute();
		System.out.println("--------------------");
		
		//Object creation
		AllGlobalMembers object = new AllGlobalMembers();
		object.rum();
		System.out.println("non static num ="+object.num);
	}
}

