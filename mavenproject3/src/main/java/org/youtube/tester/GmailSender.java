/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.tester;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

public class GmailSender {
    public static void main(String[] args) throws MessagingException {
        //Java use gmail to send email
        //https://www.google.com/search?q=Java+use+gmail+to+send+email&rlz=1C5OZZY_enUS1221US1223&oq=Java+use+gmail+to+send+email&gs_lcrp=EgZjaHJvbWUyBggAEEUYOTIICAEQABgWGB4yCAgCEAAYFhgeMg0IAxAAGIYDGIAEGIoFMgcIBBAAGO8FMgoIBRAAGKIEGIkFMgcIBhAAGO8FMgcIBxAAGO8F0gEJMTgzMzBqMGo5qAIGsAIB&sourceid=chrome&source=chrome.ob&ie=UTF-8
        String from ;
        from = "hintonandrew510@gmail.com";
        String appPassword ;
        appPassword = "czum pdko cqpg yysz";
        String to = "andrew.alexander.hinton@gmail.com";

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, appPassword);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(from));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject("Test from Java");
        message.setText("Hello from Gmail SMTP!");

        Transport.send(message);
    }
}

