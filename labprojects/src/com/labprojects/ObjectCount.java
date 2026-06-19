package com.labprojects;

public class ObjectCount {

	static int cnt;
	 {
		cnt++;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ObjectCount a = new ObjectCount();
		ObjectCount b = new ObjectCount();
		ObjectCount c = new ObjectCount();
		ObjectCount d = new ObjectCount();
		System.out.println(cnt);
	}

}
