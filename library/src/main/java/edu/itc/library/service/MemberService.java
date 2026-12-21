package edu.itc.library.service;

import edu.itc.library.domain.Member;
import edu.itc.library.domain.MemberRepository;
import edu.itc.library.domain.Notification;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MemberService {
    private final MemberRepository members;
    private final NotificationService notifications;

    public MemberService(MemberRepository members, NotificationService notifications) {
        this.members = members;
        this.notifications = notifications;
    }

    public Member register(Member member) {
        Member saved = members.save(member);
        notifications.notify(saved, new Notification("Welcome to the ITC library", "Your card is active."));
        return saved;
    }

    public Member find(UUID id) {
        return members.findById(id).orElseThrow();
    }
}
