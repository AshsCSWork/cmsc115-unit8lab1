# unit8_lab1

# Lab Reflection: Git Version Control + Debugging (BuggyProgram)

## Ash Heimbach

## GitHub Repository URL
https://github.com/AshsCSWork/unit8_lab1

# Commit 1: Initial Commit
## What did I include in this commit?
- The starter project: BuggyProgram.java, the three JUnit test classes (Task1Test, Task2Test, Task3Test), README.md and pom.xml.

## What was the purpose of the commit?
- To save the original buggy version as a baseline, so I could compare my fixes against it later.

# Commit 2: Task 1 (getGrade)
## Which tests in Task1Test were failing before your fix?
- exceeds, meets, and meets80

## What was the issue in the code?
- The return values for "Exceeds" and "Meets" were swapped. The comparisons also used ">" instead of ">=" so a score of 80 returned "Does Not Meet".

## What change did you make to fix it?
- I swapped the incorrect labels with the right ones so scores of 90 and above return "Exceeds" and scores of 80 and above return "Meets". I changed ">" to ">=" in both comparisons.

## How did the tests help guide your fix?
- The failure messages showed the expected and actual values. For a score of 95, "Exceeds" was expected but "Meets" was returned, showing me that the labels were reversed. The failing score of 80 showed that the boundary was off by one.

---

# Commit 3: Task 2 (sumEvenNumbers)

## Which test in Task2Test were failing before your fix?
- mixed, noEvens, and empty all failed with ArrayIndexOutOfBoundsException.

## What was the issue in the code?
 - The loop condition used i <= values.length, os it tried to read one index past the end of the array. The sum also started at 1 instead of 0, which would've added an extra 1 to every result.

## What change did you make to fix it?
- I changed the loop to i < values.length and initialized sum to 0.

## How did the tests help guide your fix?
- The exception messages pointed to the loop going one step too far. The empty test showed the crash even with an empty array. After that fix, the expected values would have shown the extra 1  from the starting sum.

---

# Commit 4: Task 3 (sumRange)

## Which tests in Task3Test were failing before your fix?
- There were no cases that failed, so there was nothing to fix.

## What was the issue in the code?
- I didn't find a logical issue in sumRange. The loop starts at start, runs through end inclusively using <=, and adds each number to a sum that starts at 0. The tests confirm it handles a normal range, a single value, and negative numbers.

## What change did you make to fix it?
- No code change was needed.

## How did the tests help guide your fix?
- Running the tests first showed me this method was already correct, so I didn't waste time changing working code.

---

# Overall Reflection


## Which task was the easiest to fix? Why?
- Task 3, because the method was already correct so there was nothing to change.


## Which task was the most difficult? Why?
- Task 2, because it had two seperate bugs. The wrong starting value for sum was initially hidden by the loop crashing with an ArrayIndexOutOfBoundsException.


## How did Git help you track your progress through the debugging process?
- Each commit saved one fix with a clear message, so I could see exactly what changed for each task. If a change had broken something, I could have gone back to an earlier commit.


##  Why is it important to make small, frequent commits when debugging code?
- When each commit holds one change, it's easy to tell which change fixed a problem or caused a new one. Small commits are also easier to undo and easier for someone else to review, versus not doing so and needing to spend more time debugging.


## What did you learn about using JUnit tests to guide debugging?
- The failing tests and their expected/actual output told me exactly which inputs were wrong, such as 80 returning "Does Not Meet". They also let me confirm each fix right away by re-running them.

---

# Commit 5: Final Reflection

## What did you complete or update before making this final commit?
- I filled in my name and repository URL, the reflections for all three tasks, and the overall reflection questions, and I checked that every section was complete.

## Why is it useful to document your work after completing a programming task?
- Writing down what was wrong and how it was fixed helps me remember it later. It also helps other people understand the changes without reading every line of code.