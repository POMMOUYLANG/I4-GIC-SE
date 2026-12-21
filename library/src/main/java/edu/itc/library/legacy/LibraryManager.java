package edu.itc.library.legacy;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Deprecated(forRemoval = true)
@Service
public class LibraryManager {
    private final JdbcTemplate jdbc;
    private final JavaMailSender mail;
    private final TwilioClient sms;
    private final StripeClient stripe;
    private final PdfWriter pdf;

    public LibraryManager(
            JdbcTemplate jdbc,
            JavaMailSender mail,
            TwilioClient sms,
            StripeClient stripe,
            PdfWriter pdf) {
        this.jdbc = jdbc;
        this.mail = mail;
        this.sms = sms;
        this.stripe = stripe;
        this.pdf = pdf;
    }

    public void borrow(String memberId, String barcode) {
        Map<String, Object> m = jdbc.queryForMap("select * from member where id = ?", memberId);
        int limit = "STUDENT".equals(m.get("type")) ? 5 : "STAFF".equals(m.get("type")) ? 10 : 0;
        int active = jdbc.queryForObject(
                "select count(*) from loan where member_id = ? and returned_on is null",
                Integer.class,
                memberId);
        if (active >= limit) throw new IllegalStateException("limit");
        int days = "STUDENT".equals(m.get("type")) ? 14 : 30;
        jdbc.update("insert into loan(...) values (...)", days);
        jdbc.update("update copy set status = 'ON_LOAN' where barcode = ?", barcode);
        mail.send((org.springframework.mail.SimpleMailMessage) null);
    }

    public void returnCopy(String loanId) { /* SQL + computeFine + mail */ }

    public BigDecimal computeFine(String loanId, LocalDate today) {
        Map<String, Object> loan = jdbc.queryForMap("select * from loan where id = ?", loanId);
        long late = ChronoUnit.DAYS.between((LocalDate) loan.get("due_on"), today);
        if ("STAFF".equals(loan.get("member_type"))) return BigDecimal.ZERO;
        BigDecimal fee = BigDecimal.valueOf(0.5).multiply(BigDecimal.valueOf(late));
        return fee.min(BigDecimal.valueOf(20));
    }

    public void chargeFine(String fineId, String cardToken) { /* Stripe call */ }
    public void sendOverdueNotices() { /* SMS or mail */ }
    public void exportCatalogueCsv(Path target) { /* SQL + file I/O */ }
    public void printMonthlyReport(YearMonth m) { /* SQL + pdf */ }
    public void registerMember(MemberForm form) { /* SQL + welcome mail */ }
}

interface TwilioClient {}
interface StripeClient {}
interface PdfWriter {}
record MemberForm(String name) {}
