package com.bank.accounts;

public  class Account {

	
	public double balance;
	RegisterNewBankAccount cust = null;
	
	public  String deposit(double amount,String customerId)
	{	
		if(amount>0)
		{
			 cust = RegisterNewBankAccount.fetchCustomerId(customerId);
			if(cust != null)
			{
				balance = cust.balance += amount;
				return "\u001B[32m\nAmount credited\u001B[0m";				
			}
			return "\u001B[31m\nInvalid Customer Id\u001B[0m";
		}
		return "\u001B[31m \nEnter Valid Amount\u001B[0m";
	}
	
	public String withdraw(double amount,String customerId)
	{
		if(amount>0)
		{
			 cust = RegisterNewBankAccount.fetchCustomerId(customerId);
			if(cust != null)
			{
				balance = cust.balance -= amount;
				return "\u001B[32m\n"+amount+" Rupees of Amount withdrawen successfully\u001B[0m";
			}
			return "\u001B[31m\nInvalid Customer Id\u001B[0m";
		}
		return "\u001B[31m\nEnter Valid Amount\u001B[0m";
	}

	public String showBalance(String customerAccno) {	
		cust = RegisterNewBankAccount.fetchCustomerId(customerAccno);
		return "\u001B[32m\nYour Current Balance is :"+cust.balance+"\u001B[0m";
	}

	public void accountTransfer(String senderAccNO,double amount,String recieverAccNo)
	{
		RegisterNewBankAccount sender =RegisterNewBankAccount.fetchCustomerId(senderAccNO);
		RegisterNewBankAccount reciever =RegisterNewBankAccount.fetchCustomerId(recieverAccNo);
		
		try {
			
		if(sender != null)								//verify sender account
		{
			if(sender.balance>=amount) 					//verify sender balance
			{
				if(reciever != null)					//Verify receiver account
				{
					sender.balance -= amount;
					reciever.balance += amount;
					System.out.println("\u001B[32m\nTransaction done successfully!!!");
					System.out.println("\u001B[32m\nAmount: "+amount+" rupees has Transfered from"
										+sender.customerName+" to: "
										+reciever.customerName+" Successfully\u001B[0m ");
//					System.out.println(returnCustomerObj(senderAccNO).customerName+"Updated balance is "+sender.balance);
//					System.out.println(returnCustomerObj(recieverAccNo).customerName+"Updated balance is "+sender.balance);
				}
				else
				{
					System.out.println("\u001B[31m  \nReciever Account not found\u001B[0m ");
				}
			}
			else
			{
				 				
				System.out.println("\u001B[31m \nInsufficient Balance\u001B[0m ");
			}
			
		}
		else
		{
			throw new RuntimeException("\u001B[31m \n sender Account not found\u001B[0m "); 
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	//returns customer object based on customerId
	public RegisterNewBankAccount  returnCustomerObj(String customerId)
	{
		RegisterNewBankAccount customerObj = null;
			for(RegisterNewBankAccount cust:RegisterNewBankAccount.accounts)
			{
				if((cust.customerId).equals(customerId))
				{
					customerObj= cust;
				}
				else{
					customerObj= null;
				}
				
			}
		return customerObj;
	}
	
	
		
}
