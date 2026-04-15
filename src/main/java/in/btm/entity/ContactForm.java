package in.btm.entity;

import lombok.Data;

@Data
public class ContactForm {
	private String name;
    private String email;
    private String company;
    private String website;
    private String budget;
    private String goal;
}
