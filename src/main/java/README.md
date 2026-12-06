# unit8_lab1

# Lab Reflection: Git Version Control + Debugging (BuggyProgram)

## Ash Heimbach

## GitHub Repository URL
https://github.com/AshsCSWork/unit8_lab1

# Commit 1: Initial Commit
## What did I include in this commit?
The starter project: BuggyProgram.java, the three JUnit test classes (Task1Test, Task2Test, Task3Test), README.md and pom.xml.

## What was the purpose of the commit?
To save the original buggy version as a baseline, so I could compare my fixes against it later.

# Commit 2: Task 1 (getGrade)
## Which tests in Task1Test were failing before your fix?
exceeds, meets, and meets80

## What was the issue in the code?
The return values for "Exceeds" and "Meets" were swapped. The comparisons also used ">" instead of ">=" so a score of 80 returned "Does Not Meet".

## What change did you make to fix it?
I swapped the incorrect labels with the right ones so scores of 90 and above return "Exceeds" and scores of 80 and above return "Meets". I changed ">" to ">=" in both comparisons.

## How did the tests help guide your fix?
The failure messages showed the expected and actual values. For a score of 95, "Exceeds" was expected but "Meets" was returned, showing me that the labels were reversed. The failing score of 80 showed that the boundary was off by one.