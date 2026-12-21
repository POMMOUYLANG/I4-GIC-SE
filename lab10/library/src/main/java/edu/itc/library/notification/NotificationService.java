package edu.itc.library.notification;

import edu.itc.library.fine.Fine;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class NotificationService {
    private final JavaMailSender mail;

    public NotificationService(JavaMailSender mail) {
        this.mail = mail;
    }

    @Async
    public CompletableFuture<Void> sendFineNotice(Fine fine) {
        var msg = new SimpleMailMessage();
        msg.setTo(fine.getLoan().getMember().getEmail());
        msg.setSubject("Library fine " + fine.getAmount() + " USD");
        msg.setText("Pay online: https://library.itc.edu.kh/fines/" + fine.getId());
        mail.send(msg);
        return CompletableFuture.completedFuture(null);
    }

    @Async
    public CompletableFuture<Void> notifyReservationCancelled(edu.itc.library.reservation.Reservation r) {
        return CompletableFuture.completedFuture(null);
    }

    @Async
    public CompletableFuture<Void> notifyAvailable(edu.itc.library.reservation.Reservation r) {
        return CompletableFuture.completedFuture(null);
    }
}
