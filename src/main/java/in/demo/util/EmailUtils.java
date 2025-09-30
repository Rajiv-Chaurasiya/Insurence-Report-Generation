package in.demo.util;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSender;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import jakarta.mail.internet.MimeMessage;

@Component
public class EmailUtils {

	@Autowired
	private JavaMailSender mailsender;

	public boolean sendMail(String subject, String body, String to,File f) {
		
	try {
		MimeMessage mimeMessage = mailsender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
		helper.setSubject(subject);
		helper.setText(body, true);
		helper.setTo(to);
		helper.addAttachment("Plan Info", f);
		mailsender.send(mimeMessage);
		
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}
		return true;
	}
}
