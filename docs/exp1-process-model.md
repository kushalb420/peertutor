# Experiment 1: Choosing a Process Model

Kushal Bhogi, 24BCE0909. BCSE301P Software Engineering Lab, VIT Vellore. 14 December 2026.

## 1. Project title, team and roles

**PeerTutor: Campus Peer Tutoring and Session Booking System**

I am doing this project alone, so I hold all four lab roles. As product owner I look after the scope and the backlog. As architect I draw the models. As quality lead I check each model against the earlier ones and handle testing. As scrum master and repository owner I run the board and submit on time.

## 2. Project description

Before internal exams, students look for help in scattered WhatsApp groups. There is no easy way to find a senior who knows the course, see when they are free, or make sure both people turn up. PeerTutor is meant to fix that.

A senior applies to tutor a course, and a faculty mentor checks their grade and approves them. The tutor then posts free slots. A learner searches by course code, picks a tutor and books a session, either in a study room or online. Booking costs credit points and tutoring earns them. A no-show or a late cancellation costs points too. After the session, they rate each other.

The users are learners, tutors, faculty mentors and an administrator. PeerTutor also depends on two outside services, one for video links and one for notifications. Real payments, in-app chat and session recording are out of scope.

The hard part is booking. If two learners try to take the last place at the same moment, only one should get it, and the credit balance must still be right.

## 3. Project characteristics

Each factor is rated from 1 (low) to 5 (high), as the handout asks [1].

- **Requirement clarity: 3.** The booking flow is clear, but the credit and penalty rules are not settled.
- **Expected change: 4.** Those rules will need tuning once classmates try the system.
- **Technical risk: 3.** Booking the last place and keeping credits correct are the main risks. The rest is ordinary.
- **Need for early delivery: 4.** It is most useful if booking works before CAT-2.
- **Access to users: 5.** The users are classmates and seniors, so feedback is easy to get.
- **Need for documentation: 3.** There is no regulator, but the lab needs models every week and the system stores grades.

## 4. Models considered

Six models are compared here. Four are from the handout and two are from outside it.

**Waterfall** finishes each phase before starting the next. It suits fixed requirements, which PeerTutor doesn't have [2].

**Incremental** delivers the system in planned parts. Booking could come first and credits later.

**Prototyping** shows users a quick mock-up to settle unclear requirements. It helps with screens, but the mock-up is not a working release.

**Scrum** works in short sprints from a backlog, with three roles and five events [3]. It handles change well, but it expects a team.

**Feature-Driven Development (FDD)** starts with a domain model and then builds one small feature at a time. The modelling fits this lab, but its roles need several people.

**Crystal Clear** is a light method for small teams. It asks for frequent delivery, regular reflection and easy access to users, and leaves the team to choose its own documents [4].

## 5. Weighted decision matrix

The weights add up to 100. Handling change and releasing early matter most here, so they carry the most weight.

| Criterion | Weight | Waterfall | Incremental | Prototyping | Scrum | FDD | Crystal Clear |
| --- | --- | --- | --- | --- | --- | --- | --- |
| Handles changing requirements | 25 | 1 | 3 | 4 | 5 | 4 | 5 |
| Early working release | 20 | 1 | 4 | 2 | 5 | 4 | 5 |
| Frequent user feedback | 15 | 1 | 3 | 5 | 5 | 3 | 5 |
| Risk control | 10 | 2 | 3 | 3 | 4 | 4 | 3 |
| Fits a one-person team | 15 | 4 | 4 | 4 | 3 | 2 | 5 |
| Documentation | 15 | 5 | 3 | 2 | 2 | 5 | 3 |
| Weighted score | 100 | 2.15 | 3.35 | 3.35 | 4.15 | 3.70 | 4.50 |

Each weighted score is the sum of weight × score, divided by 100. For Crystal Clear that is (25×5 + 20×5 + 15×5 + 10×3 + 15×5 + 15×3) ÷ 100 = 450 ÷ 100 = **4.50**. The other five are worked out the same way in the [spreadsheet](exp1-decision-matrix.xlsx).

## 6. Selected model and justification

> **Crystal Clear, with one-week iterations**  
> It scored 4.50 out of 5. Scrum came second with 4.15.

I chose it for four reasons.

1. **It fits one person.** Scrum's meetings and roles make little sense when I am the whole team. Crystal Clear doesn't force them on me.
2. **It delivers early.** Working software goes out often, which gives booking a chance to be ready before exams.
3. **The users are nearby.** Crystal Clear relies on easy access to users, and mine are in the same classes and hostels.
4. **It leaves room for lab documents.** I can make the UML models part of the method.

The gap to Scrum is small. If I look only at the four criteria about the product, Scrum is slightly ahead because it scores better on risk. Crystal Clear wins on team size and documentation. To cover the weaker risk score, I plan to build booking and credits early.

I also borrowed two ideas from the other models. The project starts with a throwaway prototype, and the data model is made before the main coding, as in FDD.

## 7. Tailoring

Each iteration is one week, so every lab falls inside one. Iteration 0 is for the prototype and for setting up the process. After that, pilot users get a new release every three iterations.

I am keeping the meetings short. Monday is for planning the week, and Sunday is for a 15-minute look at what worked and what didn't. On other days I leave a short note on the board. The lab session is where I show the work and collect feedback.

Work counts as done when it is committed, a classmate has been asked to look at it, the related models are updated and its card is in Done.

Experiments 2 to 10 give one main output per iteration: the WBS and schedule, ER diagram, data flow diagrams, state and activity diagrams, use-case and class diagrams, interaction diagrams, architecture, tests, and finally the UI design. The tools are ProjectLibre, MySQL Workbench, draw.io, Modelio, JUnit, Selenium, JMeter and Figma, with Git and GitHub throughout.

The [first backlog](exp1-product-backlog.csv) has 15 user stories. They are on the [GitHub board](https://github.com/users/kushalb420/projects/1) along with the lab deliverables.

## 8. Risks and how I will reduce them

**Slipping discipline.** Crystal Clear has few fixed rules, so it is easy to skip things. The weekly plan and the board are there to keep me on track.

**Nobody checking my work.** Working alone, I can miss my own mistakes. I will ask a classmate to review changes and note any feedback from the lab on the board.

**Finding serious bugs late.** A double booking or a wrong balance would hurt trust in the system, so these parts get built and tested early.

**Too many new ideas.** Feedback can keep adding work. New ideas go to the backlog first and wait for the next planning session.

## 9. Use of AI

I used Claude, an AI assistant, in this experiment. The handout asks for AI use to be recorded [1], so here is what it did and what I did.

**What I asked for.** I asked it to help me complete the experiment from the handout. It suggested the project idea, compared the models, proposed the ratings and scores, drafted the text, and set up the spreadsheet, repository and board.

**What I decided.** I chose to do a project outside the given list and to work alone. I asked for the final model to be one that is not in the handout, and I picked the tools.

**What I changed.** I checked the work against my own list of requirements and had the gaps fixed. I had the screenshots retaken, and asked for the report to be shorter and simpler.

## References

1. Anil Kumar K, “Experiment 1: Analysis and identification of suitable process models,” BCSE301P lab handout, VIT Vellore, December 2026.
2. I. Sommerville, Software Engineering, 10th ed. Pearson, 2016.
3. K. Schwaber and J. Sutherland, The Scrum Guide, November 2020. https://scrumguides.org
4. A. Cockburn, Crystal Clear: A Human-Powered Methodology for Small Teams. Addison-Wesley, 2004.
