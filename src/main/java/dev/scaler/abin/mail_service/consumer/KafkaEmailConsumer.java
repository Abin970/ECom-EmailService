package dev.scaler.abin.mail_service.consumer;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import dev.scaler.abin.mail_service.dtos.EmailDto;
import dev.scaler.abin.mail_service.util.EmailUtil;

@Component
public class KafkaEmailConsumer {
	
	@Value("${fromEmail.id}")
	private String fromEmailId;
	
	@Value("${fromEmail.password")
	private String fromEmailPassword;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	@KafkaListener(topics = "signup", groupId = "emailService")
	public void sendEmail(String message) {
        try {
            EmailDto emailDto = objectMapper.readValue(message, EmailDto.class);
            emailDto.setFrom(fromEmailId);
            
            Properties props = new Properties();
            props.put("mail.smtp.host", "172.30.129.127"); //SMTP Host
//            props.put("mail.smtp.port", "587"); //TLS Port
//            props.put("mail.smtp.auth", "true"); //enable authentication
//            props.put("mail.smtp.starttls.enable", "true"); //enable STARTTLS

            //create Authenticator object to pass in Session.getInstance argument
            Authenticator auth = new Authenticator() {
                //override the getPasswordAuthentication method
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(emailDto.getFrom(), fromEmailPassword);
                }
            };
            Session session = Session.getInstance(props, auth);

            EmailUtil.sendEmail(session, emailDto);

        }catch (JsonProcessingException exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }

}
