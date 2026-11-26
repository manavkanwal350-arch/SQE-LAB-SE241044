

# Test Plan: University Student Portal - Course Registration Module



## 1. Introduction

This test plan describes how the Course Registration module of the University Student Portal will be tested.



## 2. Objectives

- Verify that students can register for available courses.

- Verify that full and duplicate courses are rejected.

- Verify the maximum limit of 6 courses.

- Verify that students can drop courses before the deadline.



## 3. Scope

**In scope:** Course registration, seat availability, course limit, duplicate registration and course dropping.



**Out of scope:** Login, fee payment, attendance and result management.



## 4. Requirements to be Tested



| ID | Requirement |
|---|---|
| REQ-01 | A logged-in student can add an open course with available seats. |
| REQ-02 | The system shall not allow adding a full course. |
| REQ-03 | A student cannot register for more than 6 courses in a semester. |
| REQ-04 | The system shall not allow adding the same course twice. |
| REQ-05 | A student can drop a registered course before the drop deadline. |



## 5. Test Approach

- Manual testing using test cases in Microsoft Excel.

- Positive and negative testing.

- Boundary testing for the 6-course registration limit.

- Defects will be recorded in GitHub Issues.



## 6. Test Environment

- Windows 11 laptop.

- Google Chrome browser.

- University Student Portal test site.

- Registered student test account.

- Test courses with available and full seats.



## 7. Roles



| Role | Name | Responsibility |
|---|---|---|
| Test Lead | Manav Kumar | Prepare the test plan and review results. |
| Tester | Manav Kumar | Design and execute test cases. |



## 8. Schedule



| Activity | Day |
|---|---|
| Prepare test plan | Day 1 |
| Write test cases and RTM | Day 2 |
| Execute test cases | Day 3 to 4 |
| Prepare test report | Day 5 |



## 9. Entry and Exit Criteria

**Entry:** Requirements are approved, test environment is ready and test data is available.



**Exit:** All test cases are executed, no high-priority defects remain open and requirement coverage is 100%.



## 10. Risks



| Risk | Mitigation |
|---|---|
| Test portal is unavailable | Request a backup test environment. |
| Incorrect test data | Verify test data before testing. |
| Requirements change | Update test cases and RTM. |



## 11. Deliverables

- Test Plan

- Test Cases

- Requirements Traceability Matrix (RTM)

- Defect List






