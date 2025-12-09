package com.alpha.ABC.Logisticts.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.ABC.Logisticts.Service.MailService;

@RestController
public class MailController {

	@Autowired
	MailService mailService;

	@PostMapping("/sendmail")
	public void SendMail() {

		String tomail = "baddelaajay198@gmail.com";
		String sub = "This is sample Mail";
		String content = "This is dummy Mail please ignore";

		mailService.SendMail(tomail, sub, content);
	}
}
