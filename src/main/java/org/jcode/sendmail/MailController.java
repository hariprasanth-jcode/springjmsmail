package org.jcode.sendmail;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@RestController
public class MailController {

	@Autowired
	private JavaMailSender jms;
	
	@PostMapping("/mail")
	public String send(@RequestBody MailBody body) {
		
		SimpleMailMessage m=new SimpleMailMessage();
		m.setTo(body.getTo());
		m.setSubject(body.getSubject());
		m.setText(body.getBody());
		
		jms.send(m);
		
		return "Success";
	}
	
	
	@PostMapping("/sendtxt")
	public String sendBill(@RequestBody MailBody body) throws MessagingException {

	    MimeMessage message = jms.createMimeMessage();
	    MimeMessageHelper helper = new MimeMessageHelper(message, true);

	    helper.setTo(body.getTo());
	    helper.setSubject("Your Bill");
	    helper.setText("Dear Customer,\n\nPlease find your bill attached.");

	    
	    FileSystemResource file =
	            new FileSystemResource("/Users/hariprasanth/Downloads/sendmail/bill.txt");

	    helper.addAttachment("bill.txt", file);

	    jms.send(message);

	    return "Mail Sent Successfully";
	}
}
