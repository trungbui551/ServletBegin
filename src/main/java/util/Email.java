package util;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Scanner;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class Email {
// from : thapcao2005@gmail.com
// password: tqlg xzng xfws ruvz
	static final String from = "thapcao2005@gmail.com";
	 static final String password = "tqlgxzngxfwsruvz";


		public static boolean sendEmail( String to,String tieuDe, String mes) {
		System.out.println("hello");
		Properties props = new Properties();
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");

		// create Authenticator
		Authenticator auth = new Authenticator() {

			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				// TODO Auto-generated method stub
				return new PasswordAuthentication(from, password);

			}
		};
		// Phiên làm việc

		Session session = Session.getInstance(props, auth);

		MimeMessage msg = new MimeMessage(session);

		try {
			// kieu noi dung
			msg.addHeader("Content-type", "text/HTML; charset=UTF-8");
			msg.setFrom(from);
			msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to, false));
			
			// tiêu đề
			msg.setSubject(tieuDe);
			// Quy định ngày gửi
			// msg.setSentDate(new Date());
			// set noi dung co HTML
			msg.setContent(mes, "text/HTML; charset=UTF-8");
			//msg.setText(mes, "UTF-8");
			// gửi Email
			Transport.send(msg);
			System.out.println("Gửi email thành công");
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public static void main(String[] args) {
		
		
		String g1= "nakaroth12345abc@gmail.com";
	
		 
		 

		String mes="xin chào tôi là Acc phụ của bạn đây kkkkkkkkkkkkkkk";
		Email.sendEmail(g1, "heloo", mes);
	}
}
