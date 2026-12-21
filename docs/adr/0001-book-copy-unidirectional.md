# ADR-0001: Book–Copy association is unidirectional (Book → Copy)

Status: accepted | Date: 2026-09-25

## Context

The prototype maps `Book`/`Copy` both ways: `Book.copies` (`mappedBy = "book"`) and `Copy.book` (`@ManyToOne`). Our domain model (Task 2) treats Book/Copy as a composition: a copy is created by its book (`Book.addCopy()`), never moves to another ISBN and is deleted with it. The use cases navigate only one way: UC-02 counts available copies per book, UC-08 adds copies to a book, and UC-03/UC-04 work with a copy identified by its barcode and never need its book — except UC-04's "is this book reserved?", which is a query, not a navigation.

## Decision

We map Book–Copy one-way: `Book` owns `@OneToMany(cascade = ALL, orphanRemoval = true) @JoinColumn(name = "book_isbn", nullable = false) List<Copy> copies`, and `Copy` has no `book` field.

## Alternatives

- Keep the prototype's bidirectional mapping (`mappedBy` + `@ManyToOne Copy.book`): rejected because it requires keeping two fields in sync and allows re-parenting a copy.
- One-way `Copy -> Book` (`@ManyToOne` only): rejected because the whole could no longer cascade and orphan-remove its parts.

## Consequences

- Code matches the diagram (`Book "1" *-- "1..*" Copy`) and enforces composition.
- Finding the book of a copy uses a JPQL query (`ReservationRepository.findFirstWaitingFor(barcode)`).
- Hibernate issues an extra `update copy set book_isbn = ?` on insert; acceptable at library scale.
