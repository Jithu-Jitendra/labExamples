package com.labprojects;

public class staticandinstancemethods {

	//staticandinstancemethods m1 = new staticandinstancemethods();
	public static void m1()
	{
		System.out.println("m1");
		m2();
	}
	public static void m2()
	{
		System.out.println("m2");
		m3();
	}
	public static void m3()
	{
		System.out.println("m3");
		staticandinstancemethods m1 = new staticandinstancemethods();
		m1.m4();
	}
	
	public void m4()
	{
		System.out.println("m4");
		//staticandinstancemethods m1 = new staticandinstancemethods();
		m5();
	}
	public void m5()
	{
		System.out.println("m5");
		//staticandinstancemethods m1 = new staticandinstancemethods();
		m6();
	}
	public void m6()
	{
		System.out.println("m6");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		m1();

	}

}
