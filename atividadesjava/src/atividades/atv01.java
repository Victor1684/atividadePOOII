package atividades;

import atividadesPOO.AccountService;
import atividadesPOO.EmailService;
import atividadesPOO.LogService;

public class atv01 {

	public static void main(String[] args) {

		AccountService accountService = new AccountService();
		
		EmailService emailService = new EmailService();
		
		LogService logService = new LogService();
		
		String usuario="Kaio Sousa";
		
		String email="kaiosousa444@hotmail.com";
		
		String msgAccount = accountService.creatAccount(usuario, email);
		String msgEmail = emailService.sendEmailConfimation(email);
		String msgLog = logService.logAccountCreation(usuario);
		
		System.out.println(msgAccount);
		System.out.println(msgEmail);
		System.out.println(msgLog);
		
		
	}

}
