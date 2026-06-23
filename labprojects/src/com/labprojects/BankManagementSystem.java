package com.labprojects;
import java.util.*;
public class BankManagementSystem {

	Scanner sc = new Scanner(System.in);
	static int accNo = 1000;
	{
		accNo++;
		System.out.println("enter");
		custName = sc.nextLine();
		balance = sc.nextFloat();
		
	}
	String custName;
	float balance;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankManagementSystem cust1 = new BankManagementSystem();
//		cust1.custName = "sai";
//		cust1.balance = 10000.0f;
		System.out.println("AccNo :"+accNo+", Name : "+cust1.custName +", Balance : "+cust1.balance);
		BankManagementSystem cust2 = new BankManagementSystem();
//		cust2.custName = "satish";
//		cust2.balance = 25000.0f;
		System.out.println("AccNo :"+accNo+", Name : "+cust2.custName +", Balance : "+cust2.balance);
		BankManagementSystem cust3 = new BankManagementSystem();
//		cust3.custName = "sri";
//		cust3.balance = 30000.67f;
		System.out.println("AccNo :"+accNo+", Name : "+cust3.custName +", Balance : "+cust3.balance);

	}

}
