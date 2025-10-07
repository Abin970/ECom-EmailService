package dev.scaler.abin.mail_service.util;

import java.util.Date;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import dev.scaler.abin.mail_service.dtos.EmailDto;

public class EmailUtil {
	
	 public static void sendEmail(Session session, EmailDto emailDto){
		 try{
	            MimeMessage msg = new MimeMessage(session);
	            //set message headers
	            msg.addHeader("Content-type", "text/HTML; charset=UTF-8");
	            msg.addHeader("format", "flowed");
	            msg.addHeader("Content-Transfer-Encoding", "8bit");

	            msg.setFrom(new InternetAddress(emailDto.getFrom(), "NoReply-JD"));

	            msg.setReplyTo(InternetAddress.parse(emailDto.getFrom(), false));

	            msg.setSubject(emailDto.getSubject(), "UTF-8");

	            msg.setText(emailDto.getBody(), "UTF-8");

	            msg.setSentDate(new Date());

	            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailDto.getTo(), false));
	            System.out.println("Message is ready");
	            Transport.send(msg);

	            System.out.println("EMail Sent Successfully!!");
	        }
	        catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
