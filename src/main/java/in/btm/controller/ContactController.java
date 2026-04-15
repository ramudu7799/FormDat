package in.btm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.btm.entity.ContactForm;
import in.btm.entity.ContactRequest;
import in.btm.service.EmailService;

@RestController
@CrossOrigin
public class ContactController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public String sendEmail(@RequestBody ContactForm form) {
        emailService.sendEmail(form);
        return "Email sent successfully!";
    }
    
    @PostMapping("/contact")
    public String sendContact(@RequestBody ContactRequest request) {
        emailService.sendEmail(request);
        return "Email sent successfully!";
    }
    @GetMapping("/msg")
    public String sendContact() {
       
        return "Email sent successfully!";
    }
}
