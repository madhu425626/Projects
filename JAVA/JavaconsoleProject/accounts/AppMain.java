package com.bank.accounts;

public class AppMain {

	static Account bankAccount = new Account();
	
	public static void main(String[] args) {

		AppMain obj = new AppMain();
		while(true)
		{
			System.out.println(obj.BankingOptions());
			
			int choice = Integer.parseInt(IO.readln("\u001B[35menter your choice:\u001B[0m"));	
				
		switch(choice)
		{
			//new bank Account Register
			case 1-> 
			{
				RegisterNewBankAccount registerNewBankAccount =new RegisterNewBankAccount();
				System.out.println("\u001B[36m"+registerNewBankAccount.newAccount()+"\u001B[0m");
			}
			//Deposit amount
			case 2 ->
			{
				double depositAmount = Double.parseDouble(IO.readln("\u001B[35mEnter Deposit Amount :\u001B[0m"));
				String customerId	 = (IO.readln("\u001B[35mEnter Customer Account Number:\u001B[0m"));
				System.out.println(bankAccount.deposit(depositAmount,customerId ));
			}
			//withDraw Amount
			case 3->
			{
				double withdrawAmount = Double.parseDouble(IO.readln("\u001B[36mEnter withdraw Amount:\u001B[0m"));
				String customerId	 = (IO.readln("\u001B[36mEnter Customer Acc Num:\u001B[0m"));
				System.out.println(bankAccount.withdraw(withdrawAmount,customerId));
			}
			//Show Bank balance
			case 4 ->
			{
				String customerId	 = (IO.readln("\u001B[34mEnter Customer Acc Num:\u001B[0m"));
				System.out.println("\u001B[32m"+bankAccount.showBalance(customerId)+"\u001B[0m");
			}
			
			//Amount Transfer
			case 5 ->
			{
				String senderId=IO.readln("\u001B[34mEnter Sender Account Num:\u001B[0m");
				double amount  =Double.parseDouble(IO.readln("\u001B[34mEnter the Amount:\u001B[0m"));
				String recieverId=IO.readln("\u001B[34mEnter reciever Account Num:\u001B[0m");
				
				bankAccount.accountTransfer(senderId, amount, recieverId);
//				System.out.println(bankAccount.showBalance(senderId));;
//				System.out.println(bankAccount.showBalance(recieverId));;
				
			}
			
			//Exit
			case 6 ->
			{
				System.out.println("\u001B[32mThanku Buddy Have a Great Time...\u001B[0m");
				System.exit(0);
			}
			
		}
		}
	}

	public String BankingOptions()
	{
		return"\u001B[33m\n==============Welcome to Sbi============== \n"
			+ "Enter 1 for creating new Bank Account \n"
			+ "Enter 2 for deposit amount \n"
			+ "Enter 3 for withdraw amount \n"
			+ "Enter 4 for Balance Enquery \n"
			+ "Enter 5 to Amount Transfer \n"
			+ "Enter 6 to Exit\n\u001B[0m";			
	}

}
