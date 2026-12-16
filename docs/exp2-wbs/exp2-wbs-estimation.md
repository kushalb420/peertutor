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

**Expected outcomes:**

- build a WBS that follows the 100% rule and ends in work packages
- show the same project in four WBS views
- estimate effort with COCOMO and PERT
- make a Gantt chart with linked tasks, milestones and a critical path

## 3. Tools used

- ProjectLibre 1.9.8 for the schedule, Gantt chart, network diagram and workload chart
- draw.io (web version) for the WBS diagrams
- Google Sheets (web version) for the COCOMO and PERT calculations
- Git 2.55 and GitHub for the files
- Java 17, Maven and JUnit 5.10 for the starter code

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

**What differs from the handout**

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

All four views hold the same 27 packages. Only the grouping changes. For the geographic view, I assumed the team is split between Vellore and Chennai, with hosting in the cloud. The diagrams are at the end of this section, and these are the groups at the top of each one.

| View | Top-level groups |
| --- | --- |
| Product | 1 Accounts and tutor approval, 2 Availability and search, 3 Booking, 4 Credits and ratings, 5 Alerts and online sessions, 6 Administration, 7 Models and design, 8 Testing and release, 9 Project management |
| Process | 1 Project management, 2 Requirements, 3 Design, 4 Implementation, 5 Testing, 6 Deployment |
| Geographic | 1 Vellore team (backend, database, models), 2 Chennai team (screens, UI, testing), 3 Cloud (external services, hosting) |
| Role | 1 Product owner, 2 Architect, 3 Developer, 4 Quality lead, 5 Scrum master and repository owner |

Each package has one owner and takes between 8 and 22 hours, which is inside the 8 to 80 hours given in the handout.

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

I estimated PeerTutor at about 4,000 lines of code, or 4 KLOC. That is 600 lines for accounts, 750 for search, 650 for booking, 700 for credits and ratings, 450 for alerts and online sessions, 450 for administration and 400 for shared code. The cost uses an assumed rate of ₹50,000 per person-month. The size is a guess, so I also tried 3 and 5 KLOC.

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

The table gives O, M, P, Te and the standard deviation (SD) in days for every package. The hours use the share of the day I can give to that task. The sheet itself is [exp2-estimation.xlsx](exp2-estimation.xlsx).

| ID | Work package | O | M | P | Te | SD | Hours | After | Critical |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 1.1 | Sign-in and roles | 2 | 3 | 6 | 3.3 | 0.67 | 13.2 | 7.2, 7.1 | Yes |
| 1.2 | Tutor application form | 1 | 2 | 4 | 2.2 | 0.50 | 8.8 | 1.1 | Yes |
| 1.3 | Faculty approval | 1 | 2 | 4 | 2.2 | 0.50 | 8.8 | 1.2 | Yes |
| 2.1 | Availability slots | 2 | 3 | 6 | 3.3 | 0.67 | 13.2 | 1.3 | Yes |
| 2.2 | Tutor search and ranking | 2 | 4 | 7 | 4.2 | 0.83 | 16.8 | 2.1 | Yes |
| 3.1 | Booking with capacity check | 3 | 5 | 10 | 5.5 | 1.17 | 22.0 | 2.2, 4.1 | Yes |
| 3.2 | Cancellation and refund | 1 | 2 | 4 | 2.2 | 0.50 | 8.8 | 3.1 | Yes |
| 4.1 | Credit ledger and balance | 2 | 3 | 7 | 3.5 | 0.83 | 14.0 | 1.1, 2.2 | Yes |
| 4.2 | Attendance, no-show and appeals | 2 | 3 | 6 | 3.3 | 0.67 | 13.2 | 3.1, 3.2 | Yes |
| 4.3 | Tutor ratings | 1 | 2 | 3 | 2.0 | 0.33 | 8.0 | 4.2 | Yes |
| 5.1 | Email and app notifications | 2 | 3 | 5 | 3.2 | 0.50 | 12.8 | 3.2, 4.3 | Yes |
| 5.2 | Video-meeting link | 2 | 3 | 8 | 3.7 | 1.00 | 14.8 | 3.1, 5.1 | Yes |
| 6.1 | Courses and study rooms | 2 | 3 | 4 | 3.0 | 0.33 | 12.0 | 1.1, 5.2 | Yes |
| 6.2 | Credit-rule settings | 1 | 2 | 3 | 2.0 | 0.33 | 8.0 | 4.2, 6.1 | Yes |
| 7.1 | Wireframe prototype | 3 | 4 | 7 | 4.3 | 0.67 | 8.6 | None | No |
| 7.2 | ER model and database schema | 2 | 3 | 6 | 3.3 | 0.67 | 13.2 | 9.1 | Yes |
| 7.3 | DFDs and behaviour models | 4 | 6 | 10 | 6.3 | 1.00 | 12.6 | 7.2 | No |
| 7.4 | Use-case, class and interaction models | 5 | 7 | 11 | 7.3 | 1.00 | 14.6 | 7.3, 8.3 | No |
| 7.5 | Architecture and deployment model | 3 | 4 | 6 | 4.2 | 0.50 | 8.4 | 7.4 | No |
| 7.6 | UI design | 2 | 4 | 7 | 4.2 | 0.83 | 8.4 | 7.1, 7.5 | No |
| 8.1 | Unit and integration tests | 3 | 5 | 9 | 5.3 | 1.00 | 10.6 | 3.1, 7.6 | No |
| 8.2 | UI and load tests | 3 | 4 | 7 | 4.3 | 0.67 | 8.6 | 8.1, 3.2 | No |
| 8.3 | CI pipeline and pilot hosting | 2 | 4 | 7 | 4.2 | 0.83 | 8.4 | 1.1, 7.3 | No |
| 8.4 | Regression test and final release | 1 | 2 | 4 | 2.2 | 0.50 | 8.8 | 6.2, 8.2, 7.6 | Yes |
| 9.1 | Process model, WBS and estimate | 3 | 4 | 6 | 4.2 | 0.50 | 16.8 | None | Yes |
| 9.2 | Iteration planning, reviews and reflection | 45 | 50 | 55 | 50.0 | 1.67 | 20.0 | None | No |
| 9.3 | Final report and handover | 1 | 2 | 4 | 2.2 | 0.50 | 8.8 | 8.4, 9.2 | Yes |

For example, package 1.1 has O = 2, M = 3 and P = 6 days, so Te = (2 + 4 × 3 + 6) ÷ 6 = 3.3 days and the standard deviation is (6 − 2) ÷ 6 = 0.67 days.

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

## 10. Viva questions

**1. State the 100% rule. Why does it matter?**

The parts under any heading of a WBS must add up to all of its work, and nothing more. It matters because missing work is not estimated or planned, and extra work adds cost that nobody asked for.

**2. What makes a good work package?**

It has one clear deliverable, one owner and a way to check that it is done. It is small enough to estimate, usually 8 to 80 hours, and it does not overlap with another package. In PeerTutor, package 3.1 delivers booking and is accepted when two learners cannot both get the last place.

**3. When would a geographic WBS be more useful than a product WBS?**

It is more useful when teams in different places do the work, such as an offshore project. It shows what each location is responsible for and where work has to be handed over between them.

**4. What are the three modes of COCOMO and how do they differ?**

- **Organic:** a small team on a familiar kind of project, with E = 2.4 × KLOC<sup>1.05</sup>.
- **Semi-detached:** a medium project with mixed experience, with E = 3.0 × KLOC<sup>1.12</sup>.
- **Embedded:** a project with tight hardware, software or other limits, with E = 3.6 × KLOC<sup>1.20</sup>.

The effort grows faster with size from organic to embedded. PeerTutor uses the organic mode [2].

**5. Why does PERT weight the most likely value by 4?**

The most likely value happens more often than the two extremes, so it should count more. PERT is based on the beta distribution, and (O + 4M + P) ÷ 6 is a simple estimate of its average. The sum is divided by 6 because the weights are 1 + 4 + 1.

**6. What is the critical path, and what happens if a task on it slips?**

It is the longest chain of linked tasks, and it sets the earliest finish date. Tasks on it have no slack, so if one slips by two days, the project ends two days later unless time is saved on another critical task. In PeerTutor, 18 of the 27 packages are on it.

**7. What is the difference between effort and duration?**

Effort is the amount of work, in person-hours or person-months. Duration is the time it takes on the calendar. For example, booking (3.1) lasts 5.5 days, but I give it half of each 8-hour day, so the effort is 22 hours.

## 11. AI-use declaration

I used an AI assistant in this experiment. It suggested the estimates, helped prepare the WBS, the schedule and the starter code, and drafted the report and the viva answers. I approved the cost rate and the tools, asked for code to be added to the repository, and had the report changed where it was too long or missing details.

## References

1. Project Management Institute, Practice Standard for Work Breakdown Structures, 3rd ed. PMI, 2019.
2. B. W. Boehm, Software Engineering Economics. Prentice-Hall, 1981.
3. D. G. Malcolm, J. H. Roseboom, C. E. Clark and W. Fazar, “Application of a technique for research and development program evaluation,” Operations Research, vol. 7, no. 5, pp. 646–669, 1959.

*Prepared by Kushal Bhogi (24BCE0909).*
