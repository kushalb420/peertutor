# Experiment 2: Work Breakdown Structure and Estimation

## 1. Experiment details

| Item | Details |
| --- | --- |
| Course | BCSE301P Software Engineering Lab |
| Faculty | Prof Anil Kumar K, SCOPE, VIT Vellore |
| Experiment | 2 of 10 |
| Lab sessions | 2 and 3 |
| Date | 16 December 2026 |
| Student | Kushal Bhogi (24BCE0909), solo team |
| Project | PeerTutor: Campus Peer Tutoring and Session Booking System |
| Repository | https://github.com/kushalb420/peertutor |
| Folder and tag | `docs/exp2-wbs/`, tag `exp2-final` (https://github.com/kushalb420/peertutor/tree/exp2-final) |
| Estimation sheet | `docs/exp2-wbs/exp2-estimation.xlsx` |
| Schedule | `docs/exp2-wbs/peertutor-schedule.pod` and `docs/exp2-wbs/peertutor-gantt.pdf` |

## 2. Aim

To break PeerTutor into small pieces of work in four different ways (by product, process, place and role), estimate the effort, time, staffing and cost, and turn the estimate into a schedule in ProjectLibre.

## 3. Tools used

- ProjectLibre 1.9.8 for the schedule, Gantt chart, network diagram and workload chart
- draw.io (web version) for the WBS diagrams
- Google Sheets for the COCOMO and PERT calculations
- Git and GitHub for the files
- Java 17, Maven and JUnit 5 for the starter code

## 4. Brief theory

A **work breakdown structure** splits a project into pieces small enough to estimate and finish. These pieces are called work packages. The 100% rule says the pieces under any heading must cover all of its work and nothing extra [1]. The same packages can be grouped by product, process, place or role.

**COCOMO** estimates from the size of the code. For a small team on a familiar kind of project (organic mode), effort E = 2.4 × KLOC<sup>1.05</sup> person-months and duration D = 2.5 × E<sup>0.38</sup> months [2]. The average staff is E ÷ D. The answer is only as good as the size you guess.

**PERT** estimates each task separately with three values: optimistic (O), most likely (M) and pessimistic (P) [3]. The expected time is Te = (O + 4M + P) ÷ 6 and the standard deviation is (P − O) ÷ 6.

The **critical path** is the longest chain of linked tasks. If a task on it is late, the whole project is late. Tasks outside it have some spare time, called slack. Effort is the hours of work, while duration is how long it takes on the calendar.

## 5. Procedure and deviations

1. The work was listed from the 15 user stories of Experiment 1, plus the lab models, testing and project management.
2. The product view was drawn first, with 9 groups and 27 work packages. Each group was checked against the 100% rule.
3. The same 27 packages were rearranged by process, place and role.
4. Dictionary entries were written for 8 important packages.
5. The size was taken as 4 KLOC for COCOMO, and checked again at 3 and 5 KLOC.
6. O, M and P were set for all 27 packages, and the sheet worked out Te and the standard deviation.
7. The plan was built in ProjectLibre with linked tasks, five reviews and me as the only resource.
8. The workload was levelled, the baseline was saved and the Gantt chart was exported as a PDF.

**What differs from the handout** [4]

- The calculations are in Google Sheets, then exported to Excel format.
- The tasks were imported into ProjectLibre from a file made from the estimates, not typed in one by one.
- Groups 4 and 9 appear twice in the plan because their tasks happen at two different times.
- Task 7.4 waits for a fixed date, 7 January. ProjectLibre would not accept a link from 8.3 there.
- Reviews come after planning, at the three pilot releases and at the end, not after every week.

## 6. Outputs

**Files in docs/exp2-wbs**

| File | What it has |
| --- | --- |
| `peertutor-wbs.drawio` | All four WBS views. Each view is also saved as an SVG image. |
| `wbs-dictionary.md` | Dictionary entries for 8 work packages |
| `exp2-estimation.xlsx` | COCOMO and PERT calculations |
| `peertutor-schedule.pod` | ProjectLibre plan with links, resource and baseline |
| `peertutor-gantt.pdf` | Gantt chart exported from ProjectLibre |

**Work breakdown structure**

All four views hold the same 27 packages. Only the grouping changes. For the geographic view, I assumed the team is split between Vellore and Chennai, with hosting in the cloud. The diagrams are at the end of this section.

**WBS dictionary**

These are the entries for eight important packages. I own all of them, since I work alone. The role in brackets is the one I work in for that package.

| ID | Description | Deliverable | Owner | Accepted when |
| --- | --- | --- | --- | --- |
| 1.1 | Sign-in with a VIT email and one role for each user | Sign-in page and user table | Kushal Bhogi (Developer) | Only VIT email addresses can register |
| 2.1 | Weekly slots posted by a tutor, with mode and capacity | Slot form and slot list | Kushal Bhogi (Developer) | A slot that overlaps another is rejected |
| 2.2 | Search by course code, ranked by rating and nearest free slot | Search page | Kushal Bhogi (Developer) | Only approved tutors are shown |
| 3.1 | Booking a place, with capacity and credit checks | Booking page and service | Kushal Bhogi (Developer) | Two learners cannot both get the last place |
| 4.1 | A ledger of every credit and debit | Ledger table and history page | Kushal Bhogi (Developer) | The balance equals the sum of the entries |
| 7.2 | Data model for users, slots, bookings and credits | ER diagram and `schema.sql` | Kushal Bhogi (Architect) | The schema runs without errors on an empty database |
| 8.1 | Automated tests for booking, cancelling and credits | Test suite in `tests/` | Kushal Bhogi (Quality lead) | All tests pass, including the one for the last place |
| 8.3 | Build and test on every push, and a hosted copy for pilot users | Workflow file and pilot link | Kushal Bhogi (Scrum master) | A push to main runs the build, and a classmate can open the pilot |

**COCOMO estimate**

I estimated PeerTutor at about 4,000 lines of code, or 4 KLOC. The cost uses an assumed rate of ₹50,000 per person-month. The size is a guess, so I also tried 3 and 5 KLOC.

- Effort: E = 2.4 × 4<sup>1.05</sup> = 10.29 person-months
- Duration: D = 2.5 × 10.29<sup>0.38</sup> = 6.06 months
- Staff: 10.29 ÷ 6.06 = 1.7 people
- Cost: 10.29 × ₹50,000 = ₹5,14,500

| Size | Effort (person-months) | Duration (months) | Cost |
| --- | --- | --- | --- |
| 3 KLOC | 7.61 | 5.41 | ₹3,80,500 |
| **4 KLOC (used)** | **10.29** | **6.06** | **₹5,14,500** |
| 5 KLOC | 13.01 | 6.63 | ₹6,50,500 |

Changing the size by 1 KLOC moves the cost by more than ₹1,30,000, so a lot depends on that one guess.

**PERT estimate**

O, M and P for all 27 packages are in [exp2-estimation.xlsx](exp2-estimation.xlsx). For example, package 1.1 has O = 2, M = 3 and P = 6 days, so Te = (2 + 4 × 3 + 6) ÷ 6 = 3.3 days and the standard deviation is (6 − 2) ÷ 6 = 0.67 days.

The 27 packages add up to **322.2 hours**, which is about 2 person-months at 160 hours a month, or about ₹1,00,500.

COCOMO is roughly five times higher. It is based on full software projects with complete testing and documentation, while my PERT values are for a pilot built by one student. My values may also be too hopeful. I would treat the two as a low and a high limit.

**Schedule**

| Milestone | Date |
| --- | --- |
| Start | 14 December 2026 |
| Review 1: plan and data model ready | 23 December 2026 |
| Review 2: first pilot release (tutor search) | 13 January 2027 |
| Review 3: second pilot release (booking) | 28 January 2027 |
| Review 4: third pilot release (credits, ratings and alerts) | 16 February 2027 |
| Review 5: project complete | 1 March 2027 |

The plan takes **55.5 working days**, Monday to Friday. It doesn't include holidays or exam weeks, so the real dates could be later. The Gantt chart is in [peertutor-gantt.pdf](peertutor-gantt.pdf).

**Critical path:** 9.1, 7.2, 1.1, 1.2, 1.3, 2.1, 2.2, 4.1, 3.1, 3.2, 4.2, 4.3, 5.1, 5.2, 6.1, 6.2, 8.4 and 9.3. That is 18 of the 27 packages. It starts with planning and the data model, goes through the main features, and ends with the final test and report. Its standard deviation is 2.76 days, which gives about a 95% chance of finishing within 60 working days. The other design and testing tasks mostly have about 7.8 days of slack.

**Resource levelling**

I limited myself to 80% of an 8-hour day, with 50% for the main task, 25% for a side task and 5% for management.

| Plan | Duration | Highest load | Time overloaded |
| --- | --- | --- | --- |
| Before levelling | 52.2 days | 230% | 10.5 days |
| After levelling | 55.5 days | 80% | None |

Levelling removed every overload and added only 3.3 days. The first row was worked out separately from the same estimates. The second matches the workload chart in ProjectLibre.

**Starter code**

The plan puts coding after this experiment, but a small start was added so that the repository is not just documents. It has the rules for tutor slots, booking, cancelling and credits. Nine JUnit tests cover them, including one where 20 learners try to book the last place at once and only one succeeds. GitHub Actions runs the tests on every push. There are no screens, login or database yet. These are the main checks in [BookingService.java](../../src/peertutor/BookingService.java):

```java
if (booked.size() >= slot.capacity()) {
    throw new IllegalStateException("This slot is full");
}
if (ledger.balance(learner) < cost) {
    throw new IllegalStateException("You do not have enough credits");
}
ledger.add(learner, -cost, "Booked " + slot.course(), now);
booked.add(learner);
```

**Product view**

![Product view of the PeerTutor WBS](wbs-product.svg)

**Process view**

![Process view of the PeerTutor WBS](wbs-process.svg)

**Geographic view**

![Geographic view of the PeerTutor WBS](wbs-geographic.svg)

**Role view**

![Role view of the PeerTutor WBS](wbs-role.svg)

## 7. Consistency check against Experiment 1

| Item | Experiment 1 | Experiment 2 | Result |
| --- | --- | --- | --- |
| Scope | 15 user stories | Every story has a place in groups 1 to 6 | Matches |
| Lab models | Planned for Experiments 3 to 10 | Packages 7.2 to 7.6, 8.1 and 8.2 | Matches |
| Prototype | Iteration 0, 14 to 20 December | Package 7.1, 14 to 18 December | Matches |
| Pilot | Search and booking after about four weeks | Search on 13 January, booking on 28 January | Booking is later |
| Roles | Four lab roles | A developer role for the coding | Added |

Booking is about two weeks later than I first thought, because the credit ledger has to come first and I can't work on everything at once. Some models are also planned earlier than their lab week. The dates here replace the rough ones in Experiment 1.

## 8. Result

PeerTutor is now split into 27 work packages and shown in four views, with dictionary entries for 8 of them. COCOMO gave 10.29 person-months, 6.06 months, 1.7 people and ₹5,14,500, while PERT gave 322.2 hours. The ProjectLibre plan runs from 14 December 2026 to 1 March 2027 with no overload, and its baseline is saved.

## 9. Repository and tag

- **Repository:** https://github.com/kushalb420/peertutor
- **Folder:** docs/exp2-wbs
- **Tag:** exp2-final (https://github.com/kushalb420/peertutor/tree/exp2-final)

## 10. AI-use declaration

I used an AI assistant in this experiment [4]. It suggested the estimates, helped prepare the WBS, the schedule and the starter code, and drafted the report. I approved the cost rate and the tools, asked for code to be added to the repository, and had the report changed where it was too long or missing details.

## References

1. Project Management Institute, Practice Standard for Work Breakdown Structures, 3rd ed. PMI, 2019.
2. B. W. Boehm, Software Engineering Economics. Prentice-Hall, 1981.
3. D. G. Malcolm, J. H. Roseboom, C. E. Clark and W. Fazar, “Application of a technique for research and development program evaluation,” Operations Research, vol. 7, no. 5, pp. 646–669, 1959.
4. Anil Kumar K, “Experiment 2: Work breakdown structure and estimation,” BCSE301P lab handout, VIT Vellore, December 2026.

*Prepared by Kushal Bhogi (24BCE0909).*
