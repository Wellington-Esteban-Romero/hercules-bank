package com.hercules.bank.hercules_bank.account.exception;

public class AccountNotFoundException extends RuntimeException
{
	public AccountNotFoundException(Long id)
	{
		super("No se encuentra la cuenta con id= " + id);
	}

}
