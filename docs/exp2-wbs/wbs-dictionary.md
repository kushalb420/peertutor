# PeerTutor WBS dictionary

Kushal Bhogi (24BCE0909), BCSE301P Software Engineering Lab, Experiment 2

This is a one-person team, so every package has the same owner. The role in brackets is the one the owner works in for that package.

| ID | Description | Deliverable | Owner | Acceptance criterion |
|---|---|---|---|---|
| 1.1 | Sign-in with a VIT email address and one role per user: learner, tutor, faculty mentor or administrator | Sign-in page, session check, user table | Kushal Bhogi (Developer) | Only `@vitstudent.ac.in` and `@vit.ac.in` addresses can register; the role is set on first sign-in (US-01) |
| 2.1 | Weekly slots that a tutor publishes, with mode (online or room) and capacity | Slot form and slot list for tutors | Kushal Bhogi (Developer) | A slot can be added, edited and deleted; a slot that overlaps another is rejected (US-04) |
| 2.2 | Search by course code, ranked by rating and nearest free slot | Search page and ranking query | Kushal Bhogi (Developer) | Only approved tutors appear; an empty search shows a helpful message (US-05) |
| 3.1 | Booking a place in a slot, with the capacity and credit checks in one database transaction | Booking service and booking page | Kushal Bhogi (Developer) | When two learners book the last place together, exactly one succeeds; a learner without enough credits is refused (US-06) |
| 4.1 | Ledger of every credit and debit, with the balance worked out from it | Ledger table, balance and history page | Kushal Bhogi (Developer) | The balance always equals the sum of the ledger entries (US-12) |
| 7.2 | Entities, keys and relations for users, courses, slots, bookings and the credit ledger | ER diagram and `schema.sql` | Kushal Bhogi (Architect) | The schema runs without errors on an empty MySQL database and covers every noun used in US-01 to US-15 |
| 8.1 | Automated tests for booking, cancellation and the ledger | Test suite in `tests/` | Kushal Bhogi (Quality lead) | All tests pass, including the test where two learners book the last place |
| 8.3 | Build and test on every push, and a hosted copy for pilot users | Workflow file in `.github/workflows/`, pilot URL | Kushal Bhogi (Scrum master and repository owner) | A push to `main` runs the build; a classmate can open the pilot URL |
