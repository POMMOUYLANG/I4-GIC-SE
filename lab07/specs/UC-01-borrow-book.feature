Feature: UC-01 Borrow book
  As a library Member (Student or Staff)
  I want to borrow an available book copy using my university card
  So that I leave with an active loan recorded until the calculated due date

  Background:
    Given physical copy "C-778" of title "Clean Code" is registered in the Campus Library System catalogue

  Scenario: Main success scenario - Student borrows an available copy on the shelf
    Given member "s1234" has role "STUDENT" and holds a valid university card
    And the University IdP authenticates card "s1234"
    And member "s1234" owes an unpaid fine of 0.00 and is below the active loan limit
    And copy "C-778" has status "AVAILABLE"
    When member "s1234" borrows copy "C-778"
    Then an ACTIVE loan for copy "C-778" and member "s1234" exists with due date 28 days from today
    And copy "C-778" has status "ON_LOAN"

  Scenario: 2a University IdP rejects the university card
    Given member "s9990" holds an expired university card
    And the University IdP rejects card "s9990"
    And copy "C-778" has status "AVAILABLE"
    When member "s9990" borrows copy "C-778"
    Then the loan is refused with reason "AUTH_FAILED"
    And no loan record is created for copy "C-778"
    And copy "C-778" still has status "AVAILABLE"

  Scenario: 3a Outstanding unpaid fine above the 10.00 limit (R4)
    Given member "s1234" has role "STUDENT" and holds a valid university card
    And the University IdP authenticates card "s1234"
    And member "s1234" owes an unpaid fine of 12.50
    And copy "C-778" has status "AVAILABLE"
    When member "s1234" borrows copy "C-778"
    Then the loan is refused with reason "FINE_LIMIT"
    And no loan record is created for copy "C-778"
    And copy "C-778" still has status "AVAILABLE"

  Scenario: 3b Member has reached maximum allowed active loans
    Given member "s1234" has role "STUDENT" and holds a valid university card
    And the University IdP authenticates card "s1234"
    And member "s1234" owes an unpaid fine of 0.00 and has reached the maximum active loan limit
    And copy "C-778" has status "AVAILABLE"
    When member "s1234" borrows copy "C-778"
    Then the loan is refused with reason "LOAN_QUOTA_EXCEEDED"
    And no loan record is created for copy "C-778"
    And copy "C-778" still has status "AVAILABLE"

  Scenario: 5a Copy reserved on 3-day hold for another member (R3)
    Given member "s1234" has role "STUDENT" and holds a valid university card
    And the University IdP authenticates card "s1234"
    And member "s1234" owes an unpaid fine of 0.00 and is below the active loan limit
    And copy "C-778" has status "ON_HOLD" reserved for member "s9999"
    When member "s1234" borrows copy "C-778"
    Then the loan is refused with reason "RESERVED"
    And no loan record is created for copy "C-778"
    And copy "C-778" still has status "ON_HOLD"

  Scenario: 5b Copy is marked damaged or withdrawn (R6)
    Given member "s1234" has role "STUDENT" and holds a valid university card
    And the University IdP authenticates card "s1234"
    And member "s1234" owes an unpaid fine of 0.00 and is below the active loan limit
    And copy "C-778" has status "DAMAGED"
    When member "s1234" borrows copy "C-778"
    Then the loan is refused with reason "COPY_UNAVAILABLE"
    And no loan record is created for copy "C-778"
    And copy "C-778" still has status "DAMAGED"
