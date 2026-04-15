package in.btm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import in.btm.entity.ContactForm;
import in.btm.entity.ContactRequest;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender mailSender;

	public void sendEmail(ContactForm form) {

		SimpleMailMessage message = new SimpleMailMessage();

		message.setTo("sswain141@gmail.com");
		message.setSubject("New Growth Plan Request");

		String body = "New Form Submission:\n\n" + "Name: " + form.getName() + "\n" + "Email: " + form.getEmail() + "\n"
				+ "Company: " + form.getCompany() + "\n" + "Website: " + form.getWebsite() + "\n" + "Budget: "
				+ form.getBudget() + "\n\n" + "Goals:\n" + form.getGoal();

		message.setText(body);

		mailSender.send(message);
	}

	public void sendEmail(ContactRequest request) {
		SimpleMailMessage message = new SimpleMailMessage();

		message.setTo("sswain141@gmail.com");
		message.setSubject("New Lead Form Submission");

		message.setText("Name: " + request.getName() + "\n" + "Email: " + request.getEmail() + "\n" + "Phone: "
				+ request.getPhone() + "\n" + "Message: " + request.getMessage());

		message.setReplyTo(request.getEmail());

		mailSender.send(message);
	}
}