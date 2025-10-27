package com.alpha.ABC.Logisticts.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSender;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.ABC.Logisticts.Service.MailService;

@RestController
public class MailController {

	@Autowired
	MailService mailService;
	
	@GetMapping("/sendmail")
	public void sendmail() {
		String tomail = "ajitpawarqsp@gmail.com";
		String subject = "THIS IS SAMPLE MAIL";
		String content = "THIS IS DUMMY MAIL PLEASE IGNORE";
		
		
		mailService.sendMail(tomail, subject, content);
		
	}
	
	
	
}
