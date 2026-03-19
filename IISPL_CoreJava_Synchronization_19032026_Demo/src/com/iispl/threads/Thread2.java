package com.iispl.threads;

import com.iispl.entity.Account;
import com.iispl.service.WithdrawService;

public class Thread2 implements Runnable{

	Account acc;
	WithdrawService ser;
	public Thread2(Account acc,WithdrawService ser) {
		this.acc=acc;
		this.ser=ser;
	}
	@Override
	public void run() {
		ser.withdraw(acc, 500);
	}

}
