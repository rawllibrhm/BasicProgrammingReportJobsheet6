# JOBSHEET 6 – CASE STUDY: SELECTION STRUCTURES WITH GIT AND GITHUB

## Student Identity

- **Name:** Raul Ibrahim Hernov
- **Student ID (NIM):** [Fill in your NIM]
- **Class / No. Attendance:** TI-1I / [Fill in your attendance number]
- **GitHub Username:** rawllibrhm
- **Repository:** [Paste your repository URL here]

---

# 1. Objectives

The objectives of this practicum are:

1. Students can solve case studies using basic and nested selection structures.
2. Students can save and submit their work using Git and GitHub through Visual Studio Code.
3. Students can collaborate with classmates using GitHub.

---

# 2. Labs Activities

## 2.1 Initial Setup (Git and GitHub)

This setup is done once on each laptop or PC. The work in this jobsheet is saved and submitted through GitHub. The Git steps (clone, add, commit, push, pull, and sync) are done through Visual Studio Code.

### 2.1.1 Steps Done

1. Sign in to GitHub using the account listed in the Student Identity section.
2. Download and install Git from [git-scm.com](https://git-scm.com/downloads).
3. Reopen Visual Studio Code after Git installation so that Git is detected.
4. Configure the Git identity using the GitHub username and the email connected to the account.

```bash
git config --global user.name "rawllibrhm"
git config --global user.email "[Your GitHub email]"
```

5. Check that the Git configuration has been saved.

### 2.1.2 Running Results / Output Screenshot

![Git identity configuration](screenshots/01-git-configuration.png)

> Replace `screenshots/01-git-configuration.png` with the filename of your own screenshot.

---

## 2.2 Experiment 1: Setting Up a Repository

This experiment creates a repository on GitHub, clones it to the computer, and uploads the initial README file.

### 2.2.1 Steps Done

1. Create a new repository on GitHub using the repository name required by the lecturer or jobsheet.
2. Set the repository visibility according to the assignment instructions.
3. Copy the repository URL using the HTTPS option.
4. Open Visual Studio Code and select **Clone Git Repository**.
5. Paste the repository URL and select a local folder as the destination.
6. Create the required files inside the cloned repository.
7. Open **Source Control**, stage the changes, and write a clear commit message.
8. Commit the changes and Push them to GitHub.
9. Refresh the repository page to make sure the files have been uploaded.

### 2.2.2 Running Results / Output Screenshot

![GitHub repository](screenshots/02-github-repository.png)

![Repository opened in Visual Studio Code](screenshots/03-repository-vscode.png)

> Replace the image paths above with your own screenshot filenames.

---

## 2.3 Experiment 2: Case Study 1 – Basic Selection

Kedai Kopi Senja sells Kopi Susu Gula Aren for Rp18,000 per cup and gives a 10% discount on purchases of at least Rp100,000. The cashier program calculates the total price, discount, final payment, and change. If the payment is insufficient, the program displays the remaining amount that must be paid.

### 2.3.1 Java Program Code

The Java source code is available in:

[`StudiKasus1[NoPresensi].java`](StudiKasus1[NoPresensi].java)

The program applies a basic `if` selection to determine whether the customer receives a 10% discount. It then uses an `if-else` selection to determine whether the payment is sufficient.

### 2.3.2 Running Results / Output Screenshot

**Test 1 – Purchase receives a discount**

![Case Study 1 test with discount](screenshots/04-sk1-discount.png)

**Test 2 – Purchase does not receive a discount**

![Case Study 1 test without discount](screenshots/05-sk1-no-discount.png)

**Test 3 – Insufficient payment (if tested)**

![Case Study 1 insufficient payment](screenshots/06-sk1-insufficient-payment.png)

> Use screenshots of your own program execution. The filenames above are examples and can be changed.

---

## 2.4 Experiment 3: Case Study 2 – Nested Selection

The Student Affairs Division of Politeknik Negeri Malang provides award funds based on the type of student activity and its results.

- For BELMAWA, BAKORMA, or Mandiri competitions, only 1st, 2nd, and 3rd place winners are eligible.
- For PKM, the proposal must be approved for funding.
- Other activities are not eligible.
- Students who meet the competition or PKM requirements must upload four documents: Assignment Letter, Certificate, Activity Photo, and Activity Poster.
- If fewer than four documents are uploaded, the data is incomplete and the award funds are not given.

The program uses nested `if` selection with a maximum nesting depth of three levels. It asks only for the information required by the selected activity type.

### 2.4.1 Java Program Code

The Java source code is available in:

[`StudiKasus2[NoPresensi].java`](StudiKasus2[NoPresensi].java)

The program checks the activity type first. It then checks the competition rank or PKM funding status, followed by the number of uploaded documents when the student meets the eligibility condition.

### 2.4.2 Running Results / Output Screenshot

**Test 1 – Eligible competition winner with four documents**

![Case Study 2 eligible competition](screenshots/07-sk2-competition-eligible.png)

**Test 2 – Eligible competition winner with incomplete documents**

![Case Study 2 incomplete documents](screenshots/08-sk2-incomplete-documents.png)

**Test 3 – PKM proposal approved with four documents**

![Case Study 2 PKM approved](screenshots/09-sk2-pkm-approved.png)

**Test 4 – Other activity**

![Case Study 2 other activity](screenshots/10-sk2-other-activity.png)

> Replace these image paths with screenshots from your own program execution.

---

## 2.5 Experiment 4: Cross-Testing a Classmate's Program

This experiment is conducted in pairs. Each student tests a classmate's Case Study 2 program. The invited student runs the program using at least three test cases and records the results in the repository's `README.md`.

### 2.5.1 Steps Done

**Repository owner:**

1. Open the repository on GitHub.
2. Go to **Settings → Collaborators** and invite the classmate using their GitHub username.
3. After the classmate completes the test, use **Pull** or **Sync Changes** in Visual Studio Code.
4. Check the test results added to `README.md`.
5. If any result is incorrect, fix the program, then Commit and Push the correction.

**Invited student:**

1. Accept the GitHub repository invitation.
2. Clone the repository using the HTTPS URL.
3. Run the owner's `StudiKasus2[NoPresensi].java` program with at least three test cases.
4. Record the actual output and whether it matches the expected result in the table below.
5. Commit and Push the test results to the owner's repository.

### 2.5.2 Cross-Testing Results

**Test Results for Case Study 2 by [Classmate's Name]**

| No. | Activity Type | Documents | Rank / Funding Status | Expected Result | Actual Result | Correct? |
|---:|---|---:|---|---|---|---|
| 1 | BAKORMA | 3 | Rank 1 | Documents incomplete; 1 document missing. No award funds. | [Fill after testing] | [Yes/No] |
| 2 | Mandiri | 4 | Rank 0 | Not eligible; only ranks 1, 2, or 3 receive funds. | [Fill after testing] | [Yes/No] |
| 3 | PKM | 4 | Approved (1) | Eligible for award funds. | [Fill after testing] | [Yes/No] |
| 4 | Other | Not asked | Not asked | Not eligible; activity type is not covered. | [Fill after testing] | [Yes/No] |

### 2.5.3 Cross-Testing Screenshot

![Classmate cross-testing result](screenshots/11-cross-testing.png)

> This section must be completed after your classmate has actually tested the program. Do not fill in the actual results before the test is performed.

---

# 3. Conclusion

Through this practicum, I learned how to apply basic selection (`if` and `if-else`) and nested selection structures in Java to solve different problems. I also practiced using Git and GitHub to manage source code, record changes through commits, and collaborate with a classmate through cross-testing.

The practicum helped me understand how program decisions depend on input conditions and how version control supports an organized programming workflow.
