# Experiment 1: Analysis and identification of a suitable process model

| Item | Details |
|---|---|
| Course | BCSE301P Software Engineering Lab |
| Faculty | Prof Anil Kumar K, SCOPE, VIT Vellore |
| Experiment | 1 of 10 |
| Student | Kushal Bhogi (24BCE0909) |
| Project | PeerTutor: Campus Peer Tutoring and Session Booking System (own project, subject to faculty approval in Lab 1) |
| Repository | https://github.com/kushalb420/peertutor |
| Report and tag | `docs/exp1-process-model.md`, tag `exp1-final` (https://github.com/kushalb420/peertutor/tree/exp1-final) |
| Decision matrix | `docs/exp1-decision-matrix.xlsx` |
| Product backlog | `docs/exp1-product-backlog.csv` and the GitHub Projects board (https://github.com/users/kushalb420/projects/1) |

## Aim, tools and expected outcomes

**Aim:** to analyse the characteristics of the PeerTutor project and select, with written justification, the most suitable software process model.

**Tools:** Google Docs and MS Word for the report; Google Sheets for the scoring matrix (exported to `.xlsx` and committed); Git and GitHub for the repository; GitHub Projects for the team board.

**Expected outcomes:**

- compare classical (Waterfall), evolutionary (Incremental, Prototyping) and agile (Scrum, FDD, Crystal Clear) process models for one real project;
- identify the six project factors that decide which model fits PeerTutor;
- justify the choice with a weighted decision matrix and tailor the selected model for Experiments 2 to 10.

## Data used in this experiment

| Data set | File or location | What it holds |
|---|---|---|
| Project factor ratings | Section 3 below; sheet *Project Factors* in `docs/exp1-decision-matrix.xlsx` | Six factors rated 1 to 5 with a reason for each |
| Criteria, weights and model scores | Section 5 below; sheet *Decision Matrix* in `docs/exp1-decision-matrix.xlsx` | Six criteria (weights add up to 100), six models scored 1 to 5, weighted scores and ranks |
| Initial product backlog | `docs/exp1-product-backlog.csv`; issues #1 to #15 on the board | 15 user stories with MoSCoW priority, story points and acceptance criteria |

## 1. Project title, team members and roles

**Project title:** PeerTutor: Campus Peer Tutoring and Session Booking System

This is a one-person team, so all four lab roles are held by the same student. The roles are still listed separately because each one carries its own duties in every experiment.

| Role | Member | Responsibility in this project |
|---|---|---|
| Product owner | Kushal Bhogi (24BCE0909) | Owns the product backlog; keeps scope and requirements consistent from Exp 1 to Exp 10 |
| Architect | Kushal Bhogi (24BCE0909) | Leads modelling in Modelio and draw.io (Exp 3 to Exp 8) |
| Quality lead | Kushal Bhogi (24BCE0909) | Reviews each diagram against earlier ones; leads testing in Exp 9. A classmate is asked to peer-review each pull request, because a solo author cannot review their own work independently |
| Scrum master and repository owner | Kushal Bhogi (24BCE0909) | Runs the GitHub Projects board, manages the repository, tags each experiment and submits on time |

## 2. Project description

PeerTutor is a web and mobile system that connects VIT students who need help in a course (learners) with senior students who have done well in that course (peer tutors). A tutor applies for a course, and a faculty mentor checks the tutor's grade in that course before approving them. Approved tutors publish weekly availability slots; learners search by course code, see tutors ranked by rating and availability, and book a one-to-one or small-group session, either in a campus study room or online through a video-meeting link. Learners spend credit points to book and tutors earn them, and late cancellations or no-shows cost points automatically. After each session both sides rate each other, and the faculty mentor resolves disputes. An administrator manages courses, study rooms and user roles. The system solves a real problem: before internal exams, students ask for help over scattered WhatsApp groups with no way to find a qualified tutor, check their availability or hold anyone to a booking.

**Actors**

| Actor | What they do in PeerTutor |
|---|---|
| Learner (student) | Searches tutors by course, books and cancels sessions, joins the session, rates the tutor, tracks credit points |
| Peer tutor (senior student) | Applies to tutor a course, publishes availability slots, accepts or declines group requests, marks attendance, earns credit points |
| Faculty mentor | Verifies a tutor's eligibility for a course, approves or rejects tutor applications, resolves rating disputes and no-show appeals |
| Administrator | Manages courses, study rooms, credit-point rules and user roles |
| Video-meeting service (external system) | Creates a meeting link for each online session |
| Notification service (external system) | Sends email and app reminders, booking confirmations and cancellation notices |

**Scope for the semester:** tutor application and faculty verification, availability slots, tutor search and matching, booking with clash and room-capacity checks, online and offline sessions, attendance, ratings, the credit-point ledger with no-show penalties, and notifications.
**Out of scope:** payments with real money, in-app chat, exam proctoring and recording of sessions.

**Feature that adds design depth:** matching a learner to tutors by course eligibility, free slots and rating, combined with a credit-point ledger that must stay consistent when two learners try to book the last place in the same slot, or when a session is cancelled late.

## 3. Project characteristics

Each factor is rated from 1 (low) to 5 (high).

| No. | Factor | Rating | Reason |
|---|---|---|---|
| 1 | Requirement clarity | 3 | The booking flow is clear, but the matching rules, credit values and penalty rules are not yet agreed. |
| 2 | Expected requirement change | 4 | Credit values, ranking weights and cancellation windows will be tuned once classmates try the pilot. |
| 3 | Technical risk | 3 | Concurrent booking of the last slot, keeping the credit ledger consistent and the video-service integration are moderate risks; the rest is standard CRUD. |
| 4 | Need for early delivery | 4 | A usable booking version is wanted before the internal exams (CAT-2), when demand for help peaks. |
| 5 | Availability of users for feedback | 5 | Learners and tutors are classmates and seniors, reachable every week in labs and hostels. |
| 6 | Need for formal documentation or compliance | 3 | There is no regulator, but the lab requires a UML artefact every week and the system stores student grades, so data privacy matters. |

## 4. Models considered

Six models were shortlisted. Four come from the course table: Waterfall, Incremental, Prototyping and Scrum. Two come from outside it: Feature-Driven Development (FDD) and Crystal Clear. The two outside models were added because the course table has no method designed for a one- or two-person team, and none that is built around a domain model the way the lab's Exp 3 to Exp 8 are. Spiral, RUP, XP, Kanban and the V-Model were left out. Spiral's risk cycles and RUP's role set are too heavy for one person. XP's pair programming is not possible alone. Kanban suits support work without release dates. The V-Model's test traceability is meant for safety-critical systems.

| Model | Short description | Why it was considered for PeerTutor |
|---|---|---|
| Waterfall | Requirements, design, coding, testing and deployment happen once, in sequence; each phase is signed off before the next. | The lab experiments run in a fixed order (requirements, then design, then testing), which looks like a waterfall on paper. |
| Incremental | The system is planned up front and delivered in increments, each adding a working feature set (for example booking first, credits later). | Early delivery of the booking core before exams is valuable. |
| Prototyping | A quick, throwaway mock-up of the screens is shown to users to settle unclear requirements before real development. | Matching results and the booking screens are hard to specify without showing users something. |
| Scrum | Fixed-length sprints from a prioritised product backlog; three roles (product owner, scrum master, developers), five events and three artefacts. | Requirements will change and users are easy to reach. |
| Feature-Driven Development (FDD) *(not in course table)* | Five steps: develop an overall domain model, build a feature list, plan by feature, then design by feature and build by feature in iterations of two weeks or less. Each feature is a small client-valued function ("book a slot for a learner"). | PeerTutor has a clear domain (tutor, slot, booking, credit entry), and FDD's model-first style matches the UML-heavy lab. |
| Crystal Clear *(not in course table)* | Alistair Cockburn's lightest member of the Crystal family, for teams of about one to eight people. It is defined by properties rather than fixed ceremonies: frequent delivery, reflective improvement, close communication, personal safety, focus, easy access to expert users, and a technical environment with automated tests, configuration management and frequent integration. The team shapes its own methodology and its own set of work products. | It is designed for very small teams. It asks for frequent delivery and direct access to users, which PeerTutor has, and it lets the team choose its work products, so the lab's UML artefacts can be made part of the method. |

## 5. Weighted decision matrix

**Criteria and weights** (they add up to 100). The weights follow the ratings in Section 3: changing requirements and early release carry the most weight, and because this is a one-person team, low process overhead and documentation each get 15.

Weighted score = Σ (weight × score) ÷ 100. Scores run from 1 (poor fit) to 5 (excellent fit) for this project.

| Criterion | Weight | Waterfall | Incremental | Prototyping | Scrum | FDD | Crystal Clear |
|---|---:|---:|---:|---:|---:|---:|---:|
| Handles changing requirements | 25 | 1 | 3 | 4 | 5 | 4 | 5 |
| Early working release (before CAT-2) | 20 | 1 | 4 | 2 | 5 | 4 | 5 |
| Frequent user feedback | 15 | 1 | 3 | 5 | 5 | 3 | 5 |
| Risk control (booking concurrency, credit ledger) | 10 | 2 | 3 | 3 | 4 | 4 | 3 |
| Fits a one-person team with low overhead | 15 | 4 | 4 | 4 | 3 | 2 | 5 |
| Documentation and traceability (UML in Exp 2 to Exp 10) | 15 | 5 | 3 | 2 | 2 | 5 | 3 |
| **Weighted score (out of 5)** | **100** | **2.15** | **3.35** | **3.35** | **4.15** | **3.70** | **4.50** |

**Reasons for the less obvious scores**

- *Crystal Clear, team fit 5 vs Scrum 3:* Scrum's three roles and five events assume a team; with one person they become one person holding meetings with themselves. Crystal Clear fixes no roles or ceremonies and is meant for the smallest teams.
- *Crystal Clear, documentation 3 vs Scrum 2:* in Crystal the team chooses its work products during methodology shaping, so the lab's UML models can be written into the method itself. Scrum names no design documents at all.
- *Crystal Clear, risk control 3:* risk is handled only through frequent delivery and reflection, without the up-front domain model that gives FDD and Scrum's backlog ordering their edge, so it scores below them.
- *FDD, team fit 2:* FDD assumes a chief programmer, class owners and feature teams, with design and code inspections by other people; one person cannot fill these roles meaningfully.

**Calculation**

| Model | Σ (weight × score) | ÷ 100 |
|---|---|---:|
| Waterfall | 25×1 + 20×1 + 15×1 + 10×2 + 15×4 + 15×5 = 25 + 20 + 15 + 20 + 60 + 75 = 215 | 2.15 |
| Incremental | 25×3 + 20×4 + 15×3 + 10×3 + 15×4 + 15×3 = 75 + 80 + 45 + 30 + 60 + 45 = 335 | 3.35 |
| Prototyping | 25×4 + 20×2 + 15×5 + 10×3 + 15×4 + 15×2 = 100 + 40 + 75 + 30 + 60 + 30 = 335 | 3.35 |
| Scrum | 25×5 + 20×5 + 15×5 + 10×4 + 15×3 + 15×2 = 125 + 100 + 75 + 40 + 45 + 30 = 415 | 4.15 |
| FDD | 25×4 + 20×4 + 15×3 + 10×4 + 15×2 + 15×5 = 100 + 80 + 45 + 40 + 30 + 75 = 370 | 3.70 |
| Crystal Clear | 25×5 + 20×5 + 15×5 + 10×3 + 15×5 + 15×3 = 125 + 100 + 75 + 30 + 75 + 45 = 450 | 4.50 |

The same calculation is done with formulas in `docs/exp1-decision-matrix.xlsx` (sheet *Decision Matrix*: `SUMPRODUCT` of the weight column and each model column, divided by 100; the selected model is picked with `INDEX`/`MATCH` on the maximum score).

**Ranking:** Crystal Clear 4.50, Scrum 4.15, FDD 3.70, Incremental and Prototyping tied at 3.35, and Waterfall 2.15.

## 6. Selected model and justification

**Decision:** PeerTutor will use **Crystal Clear, with one-week iterations**. It starts with a one-week **Iteration 0** that combines Crystal's methodology-shaping workshop with a **throwaway prototype** of the search, booking and credit screens. It also takes **FDD's idea of a domain model built first**: Exp 3 (ER model) and Exp 6 (class model) are listed as required work products.

Crystal Clear wins by 0.35 over Scrum. The margin comes from team fit and documentation. On the four product-related criteria alone, Scrum is slightly ahead (340 against 330 weighted points, because of risk control). That gap is small, and it is covered by putting the booking and credit-ledger stories early (Section 8). Crystal Clear is chosen because it fits a single developer who also has weekly lab documentation, and it is not meaningfully weaker on anything else.

Reasons tied to this project:

1. **It is designed for teams this small.** Crystal Clear is meant for the smallest teams and fixes no roles or ceremonies. A one-person PeerTutor team does not have to act out a sprint review or a daily stand-up with itself; it keeps only the practices that help.
2. **Frequent delivery fits the CAT-2 deadline.** Crystal Clear requires working, tested code to be delivered to users regularly. With one-week iterations, a usable version of tutor search plus booking can reach classmates after about four iterations, before demand peaks at exam time.
3. **Easy access to expert users is already true.** Crystal Clear lists this as a property for success. Learners and tutors are classmates and seniors, and the faculty mentor is the course faculty, so each week's work can be shown to real users.
4. **Requirements will change, and reflective improvement handles that.** Credit values, the ranking of tutors and the cancellation window will be tuned after the pilot. The end-of-iteration reflection workshop is where both the product and the process are adjusted.
5. **The team chooses its work products, so lab documentation is part of the method.** Methodology shaping in Iteration 0 lists the UML models from Exp 2 to Exp 10 as required work products. This covers the documentation weakness that agile methods usually have.

## 7. Tailoring

**Iteration and delivery length:** one-week iterations, Monday to Sunday, so each lab session falls inside one iteration and each experiment is that iteration's documentation goal. Code is integrated every iteration, and a user-visible release goes to the pilot users every three iterations.

**Crystal Clear properties and how PeerTutor meets them:**

| Property | How it is applied |
|---|---|
| Frequent delivery | Tested increment every week; pilot release every 3 iterations |
| Reflective improvement | 15-minute reflection workshop at the end of each iteration |
| Close (osmotic) communication | With one developer this means a single board and repository that hold all the information; classmates and the faculty mentor are reached in person at each lab |
| Personal safety | Peer reviewers are asked for blunt feedback, and every issue they raise is logged on the board |
| Focus | Work-in-progress limit of 2 cards; two blocks of focus time a week with no other coursework |
| Easy access to expert users | Two or three classmate learners, one senior tutor and the faculty mentor review each pilot release |
| Technical environment | Git with pull requests, automated tests from Exp 9, CI workflow in `.github/workflows/` |

**Meetings and practices, scaled to one person:**

| Practice | When | How it runs |
|---|---|---|
| Methodology-shaping workshop | Once, in Iteration 0 (and reviewed after Exp 5) | Decide the iteration length, board columns, Definition of Done and the list of work products for Exp 2 to Exp 10 |
| Blitz planning | Start of each 3-iteration delivery, 30 minutes | Lay out the backlog cards, estimate them and pick what goes into the next release |
| Iteration planning | Monday, 20 minutes | Move the iteration's cards into the *Sprint* column on the board |
| Daily check-in | Daily, 5 minutes | A written note on the board: done, next, blocked |
| User review | At the lab session, or at each pilot release | Demo to the faculty mentor and classmate users; log their feedback as new backlog cards |
| Reflection workshop | Sunday, 15 minutes | Keep / Problems / Try list, recorded in `docs/reflection.md` |

**Definition of Done:** the code or model is committed through a pull request, a classmate has peer-reviewed it, the affected UML models are updated, the board card is in *Done*, and the experiment is tagged `expN-final`.

**Work products planned for Experiments 2 to 10:**

| Exp | Iteration | Work product | Tool |
|---|---|---|---|
| 2 | Iteration 1 | Work breakdown structure, effort estimate and Gantt chart | ProjectLibre |
| 3 | Iteration 2 | ER diagram and `schema.sql` (users, courses, slots, bookings, credit ledger); this is the first domain model | MySQL Workbench |
| 4 | Iteration 3 | Context diagram, level-1 and level-2 DFDs, data dictionary | draw.io |
| 5 | Iteration 4 | State diagram for a booking, activity diagram for search and booking | Modelio / draw.io |
| 6 | Iteration 5 | Use-case diagram with descriptions, class diagram (domain model refined) | Modelio |
| 7 | Iteration 6 | Sequence and communication diagrams for booking and cancellation | Modelio |
| 8 | Iteration 7 | Component and deployment diagrams, architecture style | Modelio / draw.io |
| 9 | Iteration 8 | Unit, UI and load tests for booking and credits | JUnit, Selenium, JMeter |
| 10 | Iteration 9 | UI design and screens | Figma (free tier) or draw.io |

**Tools:** Git and GitHub (repository, pull requests, tags), GitHub Projects (board with columns Backlog, Sprint, In progress, Review and Done, as the lab requires), Google Sheets (decision matrix, exported to .xlsx), and the modelling tools above.

**Initial product backlog:** 15 user stories with priorities and story points, in `docs/exp1-product-backlog.csv` and on the GitHub Projects board.

## 8. Risks of the chosen model and how they will be reduced

| Risk | Effect on PeerTutor | Mitigation |
|---|---|---|
| Crystal Clear gives few fixed rules, so discipline can slip | Iterations drift and no increment is delivered | The practices are fixed in Iteration 0 and written in this report; the board shows each iteration's due date |
| No independent review, because one person does everything | Errors in diagrams or code go unnoticed | A classmate peer-reviews every pull request; the quality-lead checklist is run before each tag; faculty feedback in the lab is logged as backlog cards |
| The method is less well known than Scrum | Reviewers and the viva expect Scrum terms | The tailoring table maps each Crystal practice to its Scrum equivalent; the board uses the lab's standard columns |
| Risk handling relies only on frequent delivery (lowest risk score, 3) | Double booking of the last slot or wrong credit balances are found late | Booking and ledger stories are placed high on the backlog; booking runs in a single database transaction with a row lock; tests for them are written first (Exp 9) |
| Scope creep from constant user feedback | The core booking feature is late for CAT-2 | MoSCoW priorities; each delivery has one goal fixed at blitz planning; new ideas go to the backlog |
| The Iteration 0 prototype is mistaken for the product | Throwaway screens end up in the code base | The prototype stays as wireframes and is not committed to `src/` |

---

*Prepared by Kushal Bhogi (24BCE0909).*
