package com.hercules.bank.hercules_bank.transaction.exception;

public class AccountNotActiveException extends RuntimeException
{
	public AccountNotActiveException(Long account, String status)
	{
		super("La cuenta " + account + " no está activa para la transacción " + status);
	}
}
