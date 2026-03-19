package com.iispl.utility;

import com.iispl.entity.Account;
import com.iispl.service.WithdrawService;
import com.iispl.threads.Thread1;
import com.iispl.threads.Thread2;

public class SynchronizationDemo {

	public static void main(String[] args) {
		Account account=new Account(1000);
		WithdrawService ser=new WithdrawService();
		Thread t1=new Thread(new Thread1(account,ser) );
		Thread t2=new Thread(new Thread2(account,ser));
		t1.start();
		t2.start();
	}

}
