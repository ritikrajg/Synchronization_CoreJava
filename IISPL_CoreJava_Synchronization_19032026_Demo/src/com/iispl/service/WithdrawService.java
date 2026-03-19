package com.iispl.service;

import com.iispl.entity.Account;

public class WithdrawService {

	//Service will help us to withdraw money.
	public void withdraw(Account account,double balance) {
		if(balance<=0) {
			System.out.println("Balance must be greater than 0.");
		}
		if(account.getBalance()<balance) {
			System.out.println("Insufficient balance.");
			return;
		}
		account.setBalance(account.getBalance()-balance);
		System.out.println("Balance: "+account.getBalance());
	}
}
