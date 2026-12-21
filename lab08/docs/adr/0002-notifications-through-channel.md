# ADR-0002: Notifications go through `NotificationChannel`; services never see `JavaMailSender`

Status: accepted | Date: 2026-09-25

## Context

In the prototype `LoanService` and `MemberService` both hold a `JavaMailSender` and send e-mail themselves, while an `EmailChannel implements NotificationChannel` exists that nothing injects. UC-07 requires notices by e-mail or SMS according to the member's preference, UC-01 a welcome message and UC-04 a "reservation ready" message.

## Decision

We route every notification through `NotificationService`, which holds `"1..*"` `NotificationChannel` ports (`EmailChannel`, `SmsChannel` in `infrastructure`) and picks the first channel whose `supports(member.preference())` is true; no class in `service` has a field of a `org.springframework.mail` type.

## Alternatives

- Keep `JavaMailSender` in the services: rejected because it couples use-case logic to Spring Mail (DIP) and blocks SMS/unit testing.
- Spring application events (`ApplicationEventPublisher`): rejected for now because the flow becomes implicit and the class diagram no longer shows who notifies whom.

## Consequences

- Adding a new channel (push, Telegram) is one new `NotificationChannel` class with no service changes (OCP).
- `NotificationService` is unit-testable with fake channels; `LoanService`/`MemberService` lose a dependency each.
- Spring must find at least one `NotificationChannel` bean (constructor fails fast on an empty list).
