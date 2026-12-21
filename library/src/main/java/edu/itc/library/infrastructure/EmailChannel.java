package edu.itc.library.infrastructure;

import edu.itc.library.domain.ContactPreference;
import edu.itc.library.domain.Member;
import edu.itc.library.domain.Notification;
import edu.itc.library.domain.NotificationChannel;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailChannel implements NotificationChannel {
    private final JavaMailSender sender;

    public EmailChannel(JavaMailSender sender) {
        this.sender = sender;
    }

    @Override
    public boolean supports(ContactPreference preference) {
        return preference == ContactPreference.EMAIL;
    }

    @Override
    public void send(Member to, Notification notification) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to.email().address());
        message.setSubject(notification.subject());
        message.setText(notification.body());
        sender.send(message);
    }
}
