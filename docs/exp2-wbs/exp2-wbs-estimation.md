# Experiment 2: Work Breakdown Structure and Estimation

Kushal Bhogi, 24BCE0909. BCSE301P Software Engineering Lab, VIT Vellore. 16 December 2026.

## 1. Experiment details

This is Experiment 2, Work Breakdown Structure and Estimation, for the PeerTutor project. It is dated 16 December 2026, and I am working as a solo team.

## 2. Aim

To break PeerTutor into small pieces of work in four different ways, estimate the effort, time and cost, and turn that into a schedule.

## 3. Tools used

I used ProjectLibre 1.9.8 for the schedule, draw.io (web version) for the WBS diagrams, Google Sheets for the calculations, and Git and GitHub for the files. The starter code uses Java 17, Maven and JUnit 5.

## 4. Brief theory

A **work breakdown structure** splits a project into pieces small enough to estimate and finish. These pieces are called work packages. The 100% rule says the pieces under any heading must cover all of its work and nothing extra [1].

**COCOMO** estimates from the size of the code. For a small team on a familiar kind of project (organic mode), effort E = 2.4 × KLOC<sup>1.05</sup> person-months and duration D = 2.5 × E<sup>0.38</sup> months [2]. The answer is only as good as the size you guess.

**PERT** estimates each task separately with three values: optimistic (O), most likely (M) and pessimistic (P) [3]. The expected time is Te = (O + 4M + P) ÷ 6.

The **critical path** is the longest chain of linked tasks. If a task on it is late, the whole project is late. Tasks outside it have some spare time, called slack.

## 5. Procedure and deviations

The starting point was the 15 user stories from Experiment 1, plus the lab models, testing and project management. That gave 27 work packages in 9 groups. The product view was drawn first, and the same packages were then rearranged by process, place and role. Next came the COCOMO and PERT sheet. Last, the plan was built in ProjectLibre, the workload was levelled and the baseline was saved.

A few things differ from the handout [4]:

- The calculations are in Google Sheets, then exported to Excel format.
- The tasks were imported into ProjectLibre from a file made from the estimates, not typed in one by one.
- Groups 4 and 9 appear twice in the plan because their tasks happen at two different times.
- Task 7.4 waits for a fixed date, 7 January. ProjectLibre would not accept a link from 8.3 there.
- Reviews come after planning, at the three pilot releases and at the end, not after every week.

## 6. Outputs

### Work breakdown structure

All four views hold the same 27 packages. Only the grouping changes. For the geographic view, I assumed the team is split between Vellore and Chennai, with hosting in the cloud. The diagrams are at the end of this section.

The dictionary describes the important packages. Five of the eight entries are below, and the rest are in [wbs-dictionary.md](wbs-dictionary.md). I own all of them, since I work alone.

| ID | Work package | What it delivers | Accepted when |
| --- | --- | --- | --- |
| 1.1 | Sign-in with a VIT email and a role for each user | Sign-in page and user table | Only VIT email addresses can register |
| 2.2 | Search by course code | Search page, ranked by rating and nearest free slot | Only approved tutors are shown |
| 3.1 | Booking a place, with capacity and credit checks | Booking page and service | Two learners cannot both get the last place |
| 4.1 | A ledger of every credit and debit | Ledger table and history page | The balance equals the sum of the entries |
| 7.2 | Data model for users, slots, bookings and credits | ER diagram and schema.sql | The schema runs without errors on an empty database |

### Effort and cost

I estimated PeerTutor at about 4,000 lines of code, or 4 KLOC. COCOMO then gives **10.29 person-months** of effort over **6.06 months**, or about 1.7 people. At an assumed ₹50,000 per person-month, the cost is **₹5,14,500**.

The size is a guess, so I also tried 3 and 5 KLOC. The cost moves between ₹3,80,500 and ₹6,50,500, which shows how much depends on that one number.

PERT gives a much smaller answer. The 27 packages add up to **322.2 hours**, or about 2 person-months. COCOMO is roughly five times higher. It is based on full software projects with complete testing and documentation, while my PERT values are for a pilot built by one student. My values may also be too hopeful. I would treat the two as a low and a high limit.

### Schedule

The plan runs from 14 December 2026 to 1 March 2027, which is **55.5 working days**. It doesn't include holidays or exam weeks, so the real dates could be later.

The main dates are the plan and data model on 23 December, tutor search on 13 January, booking on 28 January, ratings and alerts on 16 February, and the finish on 1 March.

The critical path has 18 of the 27 packages. It starts with planning and the data model, goes through sign-in, search, the credit ledger, booking, ratings, alerts and the admin pages, and ends with the final test and report. PERT gives about a 95% chance of finishing within 60 working days. The other design and testing tasks mostly have about 7.8 days of slack.

Before levelling, the plan took 52.2 days but needed me to work at up to 230% of a normal day. I limited myself to 80%. That removed every overload and added only 3.3 days. The Gantt chart is in [peertutor-gantt.pdf](peertutor-gantt.pdf).

### Starter code

The plan puts coding after this experiment, but a small start was added so that the repository is not just documents. It has the rules for tutor slots, booking, cancelling and credits. Nine JUnit tests cover them, including one where 20 learners try to book the last place at once and only one succeeds. GitHub Actions runs the tests on every push. There are no screens, login or database yet.

The main checks are in [BookingService.java](../../src/peertutor/BookingService.java).

**Product view**

![Product view of the PeerTutor WBS](wbs-product.svg)

**Process view**

![Process view of the PeerTutor WBS](wbs-process.svg)

**Geographic view**

![Geographic view of the PeerTutor WBS](wbs-geographic.svg)

**Role view**

![Role view of the PeerTutor WBS](wbs-role.svg)

## 7. Consistency with Experiment 1

Most of it matches. All 15 user stories have a place in the WBS, the lab models are included as packages, and the prototype still falls in Iteration 0.

Two things changed. Experiment 1 said search and booking would be ready after about four weeks. Search still fits that, but booking is now planned for 28 January, about two weeks later, because the credit ledger has to come first. I also added a developer role, which I had missed in Experiment 1.

## 8. Result

PeerTutor is now split into 27 work packages and shown in four views. COCOMO gave 10.29 person-months and ₹5,14,500, while PERT gave 322.2 hours. The ProjectLibre plan finishes on 1 March 2027 with no overload, and its baseline is saved.

## 9. Repository and tag

The files are at https://github.com/kushalb420/peertutor in the folder docs/exp2-wbs, under the tag exp2-final.

## 10. Use of AI

I used Claude, an AI assistant, in this experiment. The handout asks for AI use to be recorded [4], so here is what it did and what I did.

**What I asked for.** I asked it to complete this experiment in the same way as the first. It prepared the WBS views, the estimates and the text, built the spreadsheet and the ProjectLibre plan, and wrote the starter code and its tests.

**What I decided.** I approved the cost rate and the use of ProjectLibre. I also felt that the repository looked empty without code, which is why the starter code was added.

**What I changed.** I found the first report too long and too full of tables, so I had it rewritten in simpler words.

## References

1. Project Management Institute, Practice Standard for Work Breakdown Structures, 3rd ed. PMI, 2019.
2. B. W. Boehm, Software Engineering Economics. Prentice-Hall, 1981.
3. D. G. Malcolm, J. H. Roseboom, C. E. Clark and W. Fazar, “Application of a technique for research and development program evaluation,” Operations Research, vol. 7, no. 5, pp. 646–669, 1959.
4. Anil Kumar K, “Experiment 2: Work breakdown structure and estimation,” BCSE301P lab handout, VIT Vellore, December 2026.
