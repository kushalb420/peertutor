# PeerTutor: Campus Peer Tutoring and Session Booking System

![CI](https://github.com/kushalb420/peertutor/actions/workflows/ci.yml/badge.svg?branch=main)

BCSE301P Software Engineering Lab, VIT Vellore (Prof Anil Kumar K).

PeerTutor connects students who need help in a course with senior students who did well in it. Faculty mentors verify tutors, tutors publish availability slots, learners search and book sessions (in a study room or online), and a credit-point ledger rewards tutors and penalises no-shows.

## Team

| Member | Reg. no. | Roles |
|---|---|---|
| Kushal Bhogi | 24BCE0909 | Product owner, Architect, Quality lead, Scrum master and repository owner |

## Process model

Crystal Clear with one-week iterations, a prototyping Iteration 0, and the lab UML models as required work products. See [docs/exp1-process-model.md](docs/exp1-process-model.md).

## Plan

27 work packages, 14 December 2026 to 1 March 2027. See [docs/exp2-wbs/exp2-wbs-estimation.md](docs/exp2-wbs/exp2-wbs-estimation.md).

## Repository layout

```
peertutor/
├── README.md
├── docs/
│   ├── exp1-process-model.md      Exp 1 report
│   ├── exp1-decision-matrix.xlsx  Exp 1 weighted decision matrix
│   ├── exp1-product-backlog.csv   Exp 1 initial product backlog
│   ├── exp2-wbs/ … exp10-ui/      later experiments
├── src/                           application code (core rules so far)
├── tests/                         JUnit, Selenium, JMeter files
└── .github/workflows/             CI pipeline
```

## Workflow

- `main` is protected; changes arrive through pull requests.
- One branch per backlog item, for example `feature/exp6-class-diagram`.
- Commit messages follow `type(expN): summary`, for example `docs(exp1): add process model report`.
- Each experiment's final state is tagged `expN-final`.

## How to run

You need Java 17 and Maven.

```
mvn test
```

Only the core rules are written so far: tutor slots, booking, cancellation and the credit ledger. There are no screens, login or database yet. GitHub Actions runs the tests on every push.
