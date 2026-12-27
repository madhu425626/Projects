package com.bank.accounts;

import java.util.ArrayList;
import java.util.List;

public class RegisterNewBankAccount {

	String customerId;
	String customerName;
	double balance;
	
	
	 static List <RegisterNewBankAccount> accounts = new ArrayList<>();
	
	//Create A new Account for customer
	public String newAccount() 
	{
		String custId = IO.readln("\u001B[35menter your AccNo:\u001B[0m");
		String custName = IO.readln("\u001B[35menter your Name:\u001B[0m");
		double minBalance = Double.parseDouble(IO.readln("\u001B[35menter your amountBalance:\u001B[0m"));
			
		RegisterNewBankAccount customer = new RegisterNewBankAccount();
		customer.customerId = custId;
		customer.customerName = custName;
		customer.balance = minBalance;
		
		accounts.add(customer);
		
		return "\u001B[32m\nAccount for "+custName+" created Successfully\u001B[0m";
	}
	
	//Returns customer Details based on customer ID:
	public static RegisterNewBankAccount fetchCustomerId(String customerId) 
	{
		for(RegisterNewBankAccount cust : accounts)
		{
			if(cust.customerId.equals(customerId))
			{
				return cust;
			}
		}
		return null;	
	}
}
