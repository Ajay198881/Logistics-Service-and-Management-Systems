package com.alpha.ABC.Logisticts.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {
	
	@Autowired
	JavaMailSender javaMailSender;

	public void SendMail(String tomail, String sub, String content) {
		
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("baddelaajay02@gmail.com");
		message.setSubject(sub);
		message.setText(content);
		message.setTo(tomail);
		javaMailSender.send(message);
		
	}

	
}
