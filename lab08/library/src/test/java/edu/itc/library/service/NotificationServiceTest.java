package edu.itc.library.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import edu.itc.library.domain.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class NotificationServiceTest {
    @Test
    void smsPreferenceIsRoutedToTheSmsChannel() {
        List<String> sent = new ArrayList<>();
        NotificationChannel email = fake(ContactPreference.EMAIL, "email", sent);
        NotificationChannel sms = fake(ContactPreference.SMS, "sms", sent);
        Member bob = new Staff(UUID.randomUUID(), "Bob", new Email("bob@itc.edu"), "CS");
        bob.preferContact(ContactPreference.SMS);

        new NotificationService(List.of(email, sms), null)
                .notify(bob, new Notification("Overdue", "..."));

        assertEquals(List.of("sms"), sent);
    }

    private static NotificationChannel fake(ContactPreference p, String name, List<String> sent) {
        return new NotificationChannel() {
            @Override
            public boolean supports(ContactPreference pref) {
                return pref == p;
            }

            @Override
            public void send(Member to, Notification n) {
                sent.add(name);
            }
        };
    }
}
