package edu.itc.library.infrastructure;

import edu.itc.library.domain.ContactPreference;
import edu.itc.library.domain.Member;
import edu.itc.library.domain.Notification;
import edu.itc.library.domain.NotificationChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class SmsChannel implements NotificationChannel {
    private static final Logger log = LoggerFactory.getLogger(SmsChannel.class);

    @Override
    public boolean supports(ContactPreference preference) {
        return preference == ContactPreference.SMS;
    }

    @Override
    public void send(Member to, Notification notification) {
        log.info("SMS to {}: {}", to.phone(), notification.subject());
    }
}
