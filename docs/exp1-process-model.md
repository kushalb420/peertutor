# Experiment 1: Analysis and Identification of a Suitable Process Model

| Item | Details |
| --- | --- |
| Course | BCSE301P Software Engineering Lab |
| Faculty | Prof Anil Kumar K, SCOPE, VIT Vellore |
| Experiment | 1 of 10 |
| Lab session | 1 |
| Date | 14 December 2026 |
| Student | Kushal Bhogi (24BCE0909) |
| Project | PeerTutor: Campus Peer Tutoring and Session Booking System (own project, subject to faculty approval in Lab 1) |
| Repository | https://github.com/kushalb420/peertutor |
| Report and tag | `docs/exp1-process-model.md`, tag `exp1-final` (https://github.com/kushalb420/peertutor/tree/exp1-final) |
| Decision matrix | `docs/exp1-decision-matrix.xlsx` |
| Product backlog | `docs/exp1-product-backlog.csv` and the GitHub Projects board (https://github.com/users/kushalb420/projects/1) |

## 1. Aim, tools and outcomes

**Aim:** to study the PeerTutor project and choose the software process model that suits it best, with reasons.

**Tools:** Google Docs (web version) and MS Word 16 for the report, Google Sheets (web version) for the decision matrix, Git 2.55 and GitHub for the repository, and GitHub Projects for the board.

**Expected outcomes:**

- compare classical, evolutionary and agile process models for one real project
- find the project factors that decide which model fits
- justify the choice with a weighted decision matrix

## 2. Brief theory

A process model is the order of activities a team follows to build software, and what each activity should produce. Waterfall runs the phases once, so it needs requirements that stay fixed. Incremental and evolutionary models deliver the system in parts or use prototypes, so users see something earlier. Agile models such as Scrum work in short cycles and expect the requirements to change [1].

No single model is best for every project. The choice depends on how clear the requirements are, how risky the project is and how often users can give feedback. A weighted decision matrix makes the choice easier to explain, because each criterion gets a weight and each model gets a score.

## 3. Procedure

1. PeerTutor was described with its users, the problem and the main features.
2. The project was rated from 1 to 5 on the six factors in the handout.
3. Six models were shortlisted.
4. Weights adding up to 100 were given to six criteria.
5. Each model was scored from 1 to 5, and the weighted scores were calculated in Google Sheets.
6. The model with the best score was selected and adjusted for a one-person team.
7. The report and the matrix were committed, and the board was set up with the first backlog.

**Deviations:** FDD and Crystal Clear are not in the handout's table. Google Sheets was used in place of Calc or Excel, and the sheet was exported to Excel format.

## 4. Project title, team members and roles

**Project title:** PeerTutor: Campus Peer Tutoring and Session Booking System

I am doing this project alone, so I hold all four lab roles. I have still listed them separately because each one has its own work in every experiment.

| Role | What I do in this role |
| --- | --- |
| Product owner | Look after the backlog and keep the scope the same from Experiment 1 to 10 |
| Architect | Draw the models in Modelio and draw.io |
| Quality lead | Check each diagram against the earlier ones and lead the testing in Experiment 9 |
| Scrum master and repository owner | Run the board, manage the repository, tag each experiment and submit on time |

## 5. Project description

Before internal exams, students look for help in scattered WhatsApp groups. There is no easy way to find a senior who knows the course, see when they are free, or make sure both people turn up. PeerTutor is meant to fix that. A senior applies to tutor a course, and a faculty mentor checks their grade in it before approving them. The tutor then posts free slots for the week. A learner searches by course code, sees tutors ranked by rating and availability, and books a session, either in a study room or online. Booking costs credit points and tutoring earns them. A no-show or a late cancellation costs points too. After the session, they rate each other.

**People and systems that use PeerTutor**

| Actor | What they do |
| --- | --- |
| Learner | Searches for tutors, books and cancels sessions, rates the tutor and tracks credits |
| Peer tutor | Applies to tutor a course, posts free slots, marks attendance and earns credits |
| Faculty mentor | Approves tutors and settles disputes about ratings and no-shows |
| Administrator | Manages courses, study rooms, credit rules and user roles |
| Video-meeting service | Creates the link for an online session |
| Notification service | Sends reminders, confirmations and cancellation notices |

**In scope:** tutor approval, free slots, search, booking with room limits, attendance, ratings, credit points and notifications.

**Out of scope:** real payments, in-app chat, exam proctoring and session recording.

The hard part is booking. If two learners try to take the last place at the same moment, only one should get it, and the credit balance must still be right. The same care is needed when a session is cancelled late.

## 6. Project characteristics

Each factor is rated from 1 (low) to 5 (high), as the handout asks.

| No. | Factor | Rating | Reason |
| --- | --- | --- | --- |
| 1 | Requirement clarity | 3 | The booking flow is clear, but the credit values and penalty rules are not settled. |
| 2 | Expected requirement change | 4 | Those rules will need tuning once classmates try the system. |
| 3 | Technical risk | 3 | Booking the last place, keeping credits correct and the video service are the main risks. The rest is ordinary. |
| 4 | Need for early delivery | 4 | It is most useful if booking works before CAT-2, when demand for help is highest. |
| 5 | Availability of users for feedback | 5 | The users are classmates and seniors, so I can reach them every week. |
| 6 | Need for formal documentation | 3 | There is no regulator, but the lab needs models every week and the system stores grades. |

## 7. Models considered

Six models are compared here. Waterfall, Incremental, Prototyping and Scrum are from the handout. Feature-Driven Development (FDD) and Crystal Clear are from outside it. They were added because the handout has no method meant for a team of one or two, and none built around a domain model.

**Waterfall** finishes each phase before starting the next. The lab experiments follow a similar order, so it looks natural on paper. But it suits fixed requirements, which PeerTutor doesn't have [1].

**Incremental** plans the whole system first and then delivers it in parts. Booking could come first and credits later, which helps with the exam deadline.

**Prototyping** shows users a quick mock-up to settle unclear requirements. It would help with the search and booking screens, but the mock-up is not a working release.

**Scrum** works in short sprints from a backlog, with three roles and five events [2]. It handles change well and keeps users involved, but it expects a team.

**Feature-Driven Development (FDD)** starts with a domain model and a list of features, then designs and builds one small feature at a time. The modelling fits this lab, but its roles need several people.

**Crystal Clear** is a light method for small teams, and Cockburn describes it through properties instead of fixed ceremonies [3]. It asks for frequent delivery, regular reflection and easy access to users, and leaves the team to choose its own documents.

The others were left out early. Spiral and RUP are too heavy for one person, XP needs a pair, Kanban suits support work without release dates, and the V-Model is mostly meant for safety-critical systems.

## 8. Weighted decision matrix

The weights add up to 100 and follow the ratings in the project characteristics. Handling change and releasing early matter most here, so they carry the most weight. Scores run from 1 (poor fit) to 5 (excellent fit).

| Criterion | Weight | Waterfall | Incremental | Prototyping | Scrum | FDD | Crystal Clear |
| --- | --- | --- | --- | --- | --- | --- | --- |
| Handles changing requirements | 25 | 1 | 3 | 4 | 5 | 4 | 5 |
| Early working release | 20 | 1 | 4 | 2 | 5 | 4 | 5 |
| Frequent user feedback | 15 | 1 | 3 | 5 | 5 | 3 | 5 |
| Risk control | 10 | 2 | 3 | 3 | 4 | 4 | 3 |
| Fits a one-person team | 15 | 4 | 4 | 4 | 3 | 2 | 5 |
| Documentation | 15 | 5 | 3 | 2 | 2 | 5 | 3 |
| **Weighted score** | **100** | **2.15** | **3.35** | **3.35** | **4.15** | **3.70** | **4.50** |

**Calculation.** Each weighted score is the sum of weight × score, divided by 100.

- Waterfall: (25 + 20 + 15 + 20 + 60 + 75) ÷ 100 = 215 ÷ 100 = 2.15
- Incremental: (75 + 80 + 45 + 30 + 60 + 45) ÷ 100 = 335 ÷ 100 = 3.35
- Prototyping: (100 + 40 + 75 + 30 + 60 + 30) ÷ 100 = 335 ÷ 100 = 3.35
- Scrum: (125 + 100 + 75 + 40 + 45 + 30) ÷ 100 = 415 ÷ 100 = 4.15
- FDD: (100 + 80 + 45 + 40 + 30 + 75) ÷ 100 = 370 ÷ 100 = 3.70
- Crystal Clear: 25×5 + 20×5 + 15×5 + 10×3 + 15×5 + 15×3, which is (125 + 100 + 75 + 30 + 75 + 45) ÷ 100 = 450 ÷ 100 = **4.50**

**Why some scores may look odd**

- On team fit, Crystal Clear gets 5 and Scrum gets 3. Scrum's roles and events assume a team, and alone I would be holding meetings with myself.
- On documentation, Crystal Clear gets 3 and Scrum gets 2. Crystal Clear lets the team choose its documents, so the lab's UML models can be part of the method.
- On risk control, Crystal Clear gets only 3. It handles risk through frequent delivery and reflection, without a model made at the start as in FDD.
- On team fit, FDD gets 2 because it needs a chief programmer, class owners and people to inspect the code.

## 9. Selected model and justification

**Decision:** PeerTutor will use **Crystal Clear, with one-week iterations**. It scored 4.50 out of 5. Scrum came second with 4.15.

1. **It fits one person.** Scrum's meetings and roles make little sense when I am the whole team. Crystal Clear doesn't force them on me, so I keep only the practices that help.
2. **It delivers early.** Working software goes out often. With one-week iterations, search and booking could reach classmates after about four weeks, before exams.
3. **The users are nearby.** Crystal Clear relies on easy access to users, and mine are in the same classes and hostels.
4. **It expects change.** The credit values and the ranking of tutors will change after the pilot. The weekly reflection is the place to adjust both the product and the process.
5. **It leaves room for lab documents.** I can make the UML models part of the method, which covers a common weakness of agile methods.

The gap to Scrum is small. If I look only at the four criteria about the product, Scrum is slightly ahead (340 points against 330) because it scores better on risk. Crystal Clear wins on team size and documentation. To cover the weaker risk score, I plan to build booking and credits early.

I also borrowed two ideas from the other models. The project starts with a throwaway prototype, and the data model is made before the main coding, as in FDD.

## 10. Tailoring

Each iteration is one week, Monday to Sunday, so every lab falls inside one. Iteration 0 is for the prototype and for setting up the process. After that, pilot users get a new release every three iterations. I will keep at most two cards in progress at a time.

**Practices, scaled down to one person**

| Practice | When | How it runs |
| --- | --- | --- |
| Setting up the process | Iteration 0, checked again after Experiment 5 | Decide the iteration length, the board columns and the list of documents |
| Release planning | Every three iterations, 30 minutes | Pick the stories for the next release |
| Weekly planning | Monday, 20 minutes | Move the week's cards to the Sprint column |
| Daily note | Daily, 5 minutes | Write what is done, next and blocked |
| User review | Lab session or pilot release | Show the work and add the feedback to the backlog |
| Reflection | Sunday, 15 minutes | Note what worked and what to try next |

**Definition of done:** the work is committed, a classmate has been asked to look at it, the related models are updated and its card is in Done.

**Work planned for Experiments 2 to 10**

| Exp | Output | Tool |
| --- | --- | --- |
| 2 | Work breakdown structure, estimate and schedule | ProjectLibre |
| 3 | ER diagram and database schema | MySQL Workbench |
| 4 | Data flow diagrams and data dictionary | draw.io |
| 5 | State and activity diagrams | Modelio or draw.io |
| 6 | Use-case and class diagrams | Modelio |
| 7 | Sequence and communication diagrams | Modelio |
| 8 | Component and deployment diagrams | Modelio or draw.io |
| 9 | Unit, UI and load tests | JUnit, Selenium, JMeter |
| 10 | UI design | Figma or draw.io |

**First product backlog**

The first backlog has 15 user stories, which add up to 55 story points. They are in `docs/exp1-product-backlog.csv` and on the GitHub board, along with the lab deliverables.

| ID | User story | Priority | Points |
| --- | --- | --- | --- |
| US-01 | As a student, I want to sign in with my VIT email so that only campus users can use PeerTutor. | Must | 3 |
| US-02 | As a senior student, I want to apply to tutor a course with my grade so that I can help juniors. | Must | 3 |
| US-03 | As a faculty mentor, I want to approve or reject tutor applications for my course so that only qualified students tutor. | Must | 3 |
| US-04 | As a peer tutor, I want to publish weekly availability slots so that learners can book me. | Must | 5 |
| US-05 | As a learner, I want to search tutors by course code so that I find help for a specific subject. | Must | 5 |
| US-06 | As a learner, I want to book a free slot so that I get a confirmed session. | Must | 8 |
| US-07 | As a learner, I want to cancel a booking so that the place is freed for others. | Must | 3 |
| US-08 | As a learner, I want booking confirmations and reminders by email and app notification so that I do not miss a session. | Should | 3 |
| US-09 | As a peer tutor, I want an online session to get a video-meeting link automatically so that I do not create one by hand. | Should | 5 |
| US-10 | As a peer tutor, I want to mark attendance after a session so that credits are settled. | Must | 3 |
| US-11 | As a learner, I want to rate a tutor after a session so that good tutors rank higher. | Should | 3 |
| US-12 | As a student, I want to see my credit balance and history so that I know how many sessions I can book. | Must | 3 |
| US-13 | As a faculty mentor, I want to resolve a no-show appeal so that unfair penalties can be reversed. | Could | 3 |
| US-14 | As an administrator, I want to manage courses, study rooms and room capacities so that bookings use valid data. | Must | 3 |
| US-15 | As an administrator, I want to set the credit-point rules so that the economy can be tuned without code changes. | Could | 2 |

## 11. Risks of the chosen model and how I will reduce them

| Risk | What could happen | What I will do |
| --- | --- | --- |
| Few fixed rules, so discipline can slip | Weeks pass without a working increment | Follow the weekly plan and keep the board up to date |
| Nobody checks my work | Mistakes in diagrams or code go unnoticed | Ask a classmate to review changes and note lab feedback on the board |
| Serious bugs are found late | Double bookings or wrong credit balances | Build and test booking and credits early |
| Too many new ideas from users | Booking is late for CAT-2 | Put new ideas in the backlog until the next planning session |
| The prototype is treated as the product | Throwaway screens end up in the code | Keep the prototype as wireframes, outside the code folder |

## 12. Outputs

- **Decision matrix:** [exp1-decision-matrix.xlsx](exp1-decision-matrix.xlsx)
- **First backlog:** [exp1-product-backlog.csv](exp1-product-backlog.csv)
- **Board:** https://github.com/users/kushalb420/projects/1

## 13. Consistency check

This is the first experiment, so there is no earlier work to compare with. The scope, the roles and the 15 user stories here are the starting point for Experiment 2.

## 14. Result

Six process models were compared for PeerTutor with a weighted decision matrix. Crystal Clear with one-week iterations was selected with 4.50 out of 5 and adjusted for a one-person team. The report and the matrix are in the repository, and the board has a first backlog of 15 user stories.

## 15. Repository and tag

- **Repository:** https://github.com/kushalb420/peertutor
- **Tag:** exp1-final (https://github.com/kushalb420/peertutor/tree/exp1-final)
- **Project board:** https://github.com/users/kushalb420/projects/1

## 16. Viva questions

**1. Why is the waterfall model a poor fit for most web applications today?**

The requirements of a web application keep changing once people start using it. Waterfall fixes the requirements at the start and shows users a working system only at the end, so a wrong guess is found late and costs more to fix. Web applications are also easy to update often, and waterfall makes no use of that.

**2. How does the V-Model link each development phase to a test level?**

Each phase on the left side of the V has a matching test on the right side. Requirements are checked by acceptance testing, system design by system testing, high-level design by integration testing, and detailed module design by unit testing. Coding is at the bottom. The tests for a phase are planned during that phase, not after the code is written.

**3. What is the difference between incremental and iterative development?**

Incremental development adds a new part each time, such as booking first and ratings later. Iterative development goes back to the same part and improves it, such as changing the search ranking after feedback. Most agile projects do both.

**4. Why is risk analysis central to the spiral model?**

Every loop of the spiral starts by asking what could go wrong. The biggest risk decides what to do next, such as building a prototype or testing a difficult part. The team can also stop early if the risk is too high, before spending more money. This is why the model suits large and risky projects.

**5. When should a prototype be thrown away rather than evolved?**

It should be thrown away when it was made quickly only to understand the requirements, and its code or design is not good enough for real use. It can be evolved when it was built properly from the start on a design that can grow. The PeerTutor prototype is only a set of wireframes, so it will be thrown away.

**6. Name the three Scrum roles, the five events and the three artefacts.**

- **Roles:** Product Owner, Scrum Master and Developers
- **Events:** the Sprint, Sprint Planning, Daily Scrum, Sprint Review and Sprint Retrospective
- **Artefacts:** Product Backlog, Sprint Backlog and Increment

The 2020 Scrum Guide calls the roles accountabilities [2].

**7. Which XP practices support quality, and how?**

In test-first development, the test is written before the code, so every feature has a check. In pair programming, a second person reviews the code as it is written. Continuous integration runs the tests on every change, so errors are found early. Refactoring keeps the code simple, and small releases bring feedback sooner.

**8. Can a team combine two process models? Give an example.**

Yes. A team can take the parts that suit its project. One example is Scrum with a short prototyping sprint at the start. PeerTutor does something similar: it uses Crystal Clear, starts with a throwaway prototype, and makes the data model first, as in FDD.

## 17. AI-use declaration

I used an AI assistant in this experiment. It suggested the project idea and the scores, helped me compare the process models, and drafted the report and the viva answers. I decided to take a project outside the given list, work alone and choose a model from outside the handout. I also checked the report against my own list and had the missing parts and unclear wording fixed.

## References

1. I. Sommerville, Software Engineering, 10th ed. Pearson, 2016.
2. K. Schwaber and J. Sutherland, The Scrum Guide, November 2020. https://scrumguides.org
3. A. Cockburn, Crystal Clear: A Human-Powered Methodology for Small Teams. Addison-Wesley, 2004.

*Prepared by Kushal Bhogi (24BCE0909).*
