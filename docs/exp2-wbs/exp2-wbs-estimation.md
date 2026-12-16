# Experiment 2: Work Breakdown Structure and Estimation

## 1. Experiment details

| Item | Details |
|---|---|
| Course | BCSE301P Software Engineering Lab, VIT Vellore |
| Project | PeerTutor: campus peer tutoring and session booking system |
| Student | Kushal Bhogi, 24BCE0909 (solo team) |
| Date | 16 December 2026 |

## 2. Aim

To break PeerTutor into a work breakdown structure in four ways (product, process, geographic and role based), to estimate its effort, duration, staffing and cost, and to turn the estimate into a schedule in ProjectLibre.

## 3. Tools used

- ProjectLibre 1.9.8 (schedule, Gantt chart, network diagram, resource histogram)
- draw.io web version (WBS trees)
- Google Sheets (COCOMO and PERT calculations, exported to .xlsx)
- Git and GitHub (version control)

## 4. Brief theory

A WBS splits the whole scope into smaller deliverables until each piece can be estimated and given to one owner. The smallest pieces are called work packages. The 100% rule says the children of a node must add up to exactly the work of that node, with nothing missing and nothing extra. The same packages can be grouped by component, by life-cycle phase, by location or by role. The grouping changes, the packages do not.

Basic COCOMO estimates from the top down. In organic mode, E = 2.4 x KLOC^1.05 person-months and D = 2.5 x E^0.38 months, and the average staff is E / D. It is quick, but it is only as good as the size guess.

PERT estimates from the bottom up. Each package gets an optimistic (O), most likely (M) and pessimistic (P) duration. The expected duration is Te = (O + 4M + P) / 6 and the standard deviation is (P - O) / 6.

The critical path is the longest chain of dependent tasks. It fixes the finish date, so a delay on it delays the project. A task off the path can slip by its slack first. Effort is the work done (person-hours) and duration is the time it takes on the calendar.

## 5. Procedure and deviations

1. The deliverables were listed from the 15 user stories of Experiment 1, plus the lab models, testing, release and project management.
2. The product-based WBS was drawn first with 9 branches and 27 work packages, and the 100% rule was checked for every branch.
3. The same 27 packages were regrouped into the process, geographic (Vellore, Chennai, cloud) and role-based views.
4. Dictionary entries were written for 8 packages.
5. The size was taken as 4 KLOC and basic COCOMO (organic) was applied, with a check at 3 and 5 KLOC.
6. O, M and P were set for all 27 packages, and Te and the standard deviation were worked out in the sheet.
7. The plan was built in ProjectLibre with Te as the duration, finish-to-start links, 5 review milestones and Kushal Bhogi as the only resource.
8. The load was checked and levelled, the baseline was saved, and the Gantt chart was exported as PDF.

**Deviations from the handout**

- Google Sheets was used in place of Calc or Excel. The sheet was exported to .xlsx with its formulas.
- The tasks were brought into ProjectLibre through a Microsoft Project XML file made from the estimates, not typed in one at a time.
- In ProjectLibre the branches are listed in the order the work happens. Branches 4 and 9 each appear twice because their packages run at two different times. Package numbers are the same as in the WBS.
- Package 7.4 is held back with a start date of 7 January 2027 for levelling. The sheet shows this as a link from 8.3, but ProjectLibre read that link as circular between the two summary tasks.
- Milestones are placed at the plan review, the three pilot releases and the finish, and not at the end of every one-week iteration.

## 6. Outputs

**Files in docs/exp2-wbs/**

| File | Content |
|---|---|
| `peertutor-wbs.drawio` | All four WBS views, one per page |
| `wbs-product.svg`, `wbs-process.svg`, `wbs-geographic.svg`, `wbs-role.svg` | The four views as images |
| `wbs-dictionary.md` | Dictionary entries for 8 work packages |
| `exp2-estimation.xlsx` | COCOMO and PERT calculations |
| `peertutor-schedule.pod` | ProjectLibre plan with links, resource and baseline |
| `peertutor-gantt.pdf` | Gantt chart exported from ProjectLibre |

**COCOMO (organic mode), at a rate of ₹50,000 per person-month**

| Size | Effort (PM) | Duration (months) | Cost |
|---|---|---|---|
| 3 KLOC | 7.61 | 5.41 | ₹3,80,500 |
| 4 KLOC (used) | 10.29 | 6.06 | ₹5,14,500 |
| 5 KLOC | 13.01 | 6.63 | ₹6,50,500 |

At 4 KLOC the average staff is 10.29 / 6.06 = 1.7 people. The rate is an assumption.

**PERT (bottom up).** The 27 packages add up to 322.2 hours, which is 2.01 person-months at 160 hours a month, or about ₹1,00,500.

COCOMO gives about five times the bottom-up figure. COCOMO covers full-time industrial work with complete documentation and testing. The PERT figures cover a pilot version built by one student, and they may also be optimistic. The two figures are best read as an upper and a lower limit.

**Schedule**

| Milestone | Date |
|---|---|
| Start | 14 December 2026 |
| Review 1: plan and data model ready | 23 December 2026 |
| Review 2: pilot release 1 (tutor search) | 13 January 2027 |
| Review 3: pilot release 2 (booking) | 28 January 2027 |
| Review 4: pilot release 3 (credits, ratings, alerts) | 16 February 2027 |
| Review 5: project complete | 1 March 2027 |

The plan takes 55.5 working days on a Monday to Friday calendar. Holidays and exam weeks are not included, so they would push the dates back.

**Critical path:** 9.1, 7.2, 1.1, 1.2, 1.3, 2.1, 2.2, 4.1, 3.1, 3.2, 4.2, 4.3, 5.1, 5.2, 6.1, 6.2, 8.4, 9.3. Its standard deviation is 2.76 days, so there is about a 95% chance of finishing within 60 working days. Outside the path, 7.1 has 3.2 days of slack, 9.2 has 3.3 days, and the remaining model and testing packages have 7.8 days.

**Resource levelling.** One person is available for at most 80% of an 8-hour day: 50% for the main package, 25% for a side package and 5% for management.

| Plan | Duration | Highest load | Time overloaded |
|---|---|---|---|
| Technical links only | 52.2 days | 230% | 10.5 days |
| After levelling | 55.5 days | 80% | None |

The figures before levelling come from a separate calculation on the same estimates. The levelled load is the one shown in the ProjectLibre histogram. Levelling costs 3.3 days.

## 7. Consistency check against Experiment 1

| Item | Experiment 1 | Experiment 2 | Result |
|---|---|---|---|
| Scope | 15 user stories, US-01 to US-15 | Every story belongs to one package in branches 1 to 6 | Matches |
| Lab models | Required work products for Exp 3 to Exp 10 | Packages 7.2 to 7.6, 8.1 and 8.2 | Matches |
| Prototype | Wireframes in Iteration 0 (14 to 20 December) | 7.1 runs 14 to 18 December | Matches |
| Pilot | Search and booking after about four iterations | Search on 13 January, booking on 28 January | Search fits, booking is about two weeks later |
| Roles | Product owner, architect, quality lead, scrum master | Developer added for the coding packages | Changed |
| Lab model timing | One experiment per iteration, up to Iteration 9 | Some models are planned earlier than their lab week | Changed |

The booking release is later because one person cannot work on the models, the credit ledger and booking at the same time. The dates in this plan replace the rough pilot date in Experiment 1.

## 8. Result

PeerTutor was broken into 27 work packages and shown in four WBS views, with dictionary entries for 8 packages. COCOMO gave 10.29 person-months, 6.06 months, 1.7 people and ₹5,14,500 for 4 KLOC, and PERT gave 322.2 hours of work. The ProjectLibre plan has linked tasks, five review milestones, a levelled resource and a saved baseline. It runs from 14 December 2026 to 1 March 2027, with an 18-package critical path.

## 9. Repository and tag

- Repository: https://github.com/kushalb420/peertutor
- Folder: `docs/exp2-wbs/`
- Tag: `exp2-final`
