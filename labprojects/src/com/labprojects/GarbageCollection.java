package com.labprojects;

public class GarbageCollection {

	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		System.out.println("Garbage collected");
	}
	static void hello()
	{
		GarbageCollection gc1 = new GarbageCollection();
		System.out.println(gc1);
		System.gc();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GarbageCollection gc1 = new GarbageCollection();
		GarbageCollection gc2 = new GarbageCollection();
		GarbageCollection gc3 = new GarbageCollection();
		System.out.println(gc1);
		System.out.println(gc2);
		System.out.println(gc3);
//		gc1 = null;
//		gc2 = null;
//		gc2 = gc3;
//		gc1 = gc2;
		new GarbageCollection();
		new GarbageCollection();
		
		System.gc();
		hello();
	}

}
