# JOBSHEET 6 – CASE STUDY: SELECTION STRUCTURES WITH GIT AND GITHUB

## Student Identity

| Information | Details |
|---|---|
| Name | Raul Ibrahim Hernov |
| Attendance Number | 25 |
| Class | TI-1I |
| Student ID (NIM) | [Fill in your NIM if required] |
| GitHub Username | rawllibrhm |
| Repository | PraktikumDaspro25 |

## 1. Learning Objectives

1. Solve case studies using basic and nested selection structures.
2. Save and submit practical work using Git and GitHub through Visual Studio Code.
3. Collaborate with classmates using GitHub.

## 2. Practical Activities

### 2.1 Initial Setup

Git and GitHub were used to manage the practical files. Git identity was configured in Visual Studio Code before committing and pushing the repository.

**Screenshot – Git configuration**

![Git configuration](screenshots/01-git-configuration.png)

### 2.2 Repository Setup

The repository used for this practical assignment is `PraktikumDaspro25`.

**Screenshot – GitHub repository**

![GitHub repository](screenshots/02-github-repository.png)

**Screenshot – Repository opened in Visual Studio Code**

![Repository in VS Code](screenshots/03-repository-vscode.png)

### 2.3 Case Study 1 – Basic Selection

The program simulates the cashier system of Kedai Kopi Senja. Each cup of Kopi Susu Gula Aren costs Rp18,000. A 10% discount is applied when the subtotal reaches at least Rp100,000. The program calculates the final payment and displays the change or the remaining amount if the payment is insufficient.

**Source file:** `StudiKasus125.java`

**Screenshot – Transaction with discount**

![Transaction with discount](screenshots/04-sk1-discount.png)

**Screenshot – Transaction without discount**

![Transaction without discount](screenshots/05-sk1-no-discount.png)

**Screenshot – Insufficient payment**

![Insufficient payment](screenshots/06-sk1-insufficient-payment.png)

### 2.4 Case Study 2 – Nested Selection

The program checks whether a student is eligible for award funds based on the activity type and its requirements:

- BELMAWA, BAKORMA, and Mandiri competitions: only 1st, 2nd, or 3rd place is eligible.
- PKM: the proposal must be approved for funding.
- Other activities are not eligible.
- Students who meet the competition or PKM requirement must upload four documents: Assignment Letter, Certificate, Activity Photo, and Activity Poster.
- If fewer than four documents are uploaded, the program displays the number of missing documents and the student does not receive the award funds.

The program uses nested `if` selection with a maximum nesting depth of three levels.

**Source file:** `StudiKasus225.java`

**Screenshot – Eligible competition result**

![Eligible competition result](screenshots/07-sk2-competition-eligible.png)

**Screenshot – Incomplete documents**

![Incomplete documents](screenshots/08-sk2-incomplete-documents.png)

**Screenshot – Approved PKM result**

![Approved PKM result](screenshots/09-sk2-pkm-approved.png)

**Screenshot – Other activity result**

![Other activity result](screenshots/10-sk2-other-activity.png)

### 2.5 Cross-Testing a Classmate's Program

A classmate should run `StudiKasus225.java` using at least three test cases. Record the actual output after the test has been performed.

**Test Results for Case Study 2 by [Classmate's Name]**

| No. | Activity Type | Documents | Rank / Funding | Actual Output | Correct? |
|---:|---|---:|---|---|---|
| 1 | BAKORMA | 3 | Rank 1 | [Fill after testing] | [Yes/No] |
| 2 | Mandiri | 4 | Rank 0 | [Fill after testing] | [Yes/No] |
| 3 | PKM | 4 | Approved (1) | [Fill after testing] | [Yes/No] |
| 4 | Lainnya (Other) | 4 | Not required | [Fill after testing] | [Yes/No] |

**Screenshot – Cross-testing process**

![Cross-testing](screenshots/11-cross-testing.png)

## 3. Conclusion

Through this practical assignment, I practiced using basic and nested selection structures in Java. Case Study 1 applied an `if` selection to calculate discounts and payment changes. Case Study 2 applied nested `if` selection to verify activity types, competition rankings, PKM funding approval, and document completeness. I also practiced managing source code with Git and GitHub and collaborating through cross-testing.

---

## Repository Files

- `StudiKasus125.java` – Case Study 1.
- `StudiKasus225.java` – Case Study 2.
- `BasicProgrammingReportJobsheet6.md` – Practical report.

## Notes Before Submission

1. Keep both Java files and this Markdown file in the same repository.
2. Create a `screenshots` folder and add the screenshots using the filenames listed above, or update the image paths to match your actual filenames.
3. Replace the NIM placeholder if your lecturer requires it.
4. Ask a classmate to perform the cross-test, then fill in the actual results. Do not report unperformed tests as completed.
5. Commit and push the files to GitHub.
6. The assignment sheet requires at least two commits for each case study, with clear commit messages. Use separate commits for the work stages if you have not committed them yet.
