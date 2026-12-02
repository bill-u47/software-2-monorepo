# [Homework 34: The Java Collections Framework 1][hw34]

- **Andrew Bilyeu**: <!-- TODO: fill with first and last name (e.g., Brutus Buckeye) -->
- **bilyeu.14**: <!-- TODO: fill with OSU dot number (e.g., buckeye.17) -->
- **11/20/2026 @1:50pm**: <!-- TODO: fill out with due date and time (e.g., 10/17 @ 3:10 PM EST) -->

## Preparation

Previous students would have wanted you to know the following
before you get started (based on 1 review):

- Estimated time to complete the assignment: 0.50 hours
- Most common emotion before starting the assignment: ??
- Most common emotion while completing the assignment: ??
- Most common emotion after completing the assignment: ??

If the information above is incomplete, you can help by [providing
your own feedback][feedback-form] after completing this assignment.

## Problems

The following problems will give you practice with the java collections
framework.

### Problem 1

> Complete the reading assignment from the Collections Trail in the Java Tutorials.

### Problem 2

> For each of the following four tasks, specify which of the OSU CSE
> component families is best suited, and explain how to use it to implement
> the task. (You do not need to write any code. Just give an idea of how you
> would use the component to solve the problem.)

#### Problem 2A

> Whimsical Toys Inc (WTI) needs to record the names of all its employees.
> Every month, an employee will be chosen at random from these records to
> receive a free toy.

I would choose the Set function. Due to Set allowing random access and removal
of specific entries while remaining unique, this would be the optimal data structure
in collections for this.
#### Problem 2B

> WTI has decided that each new product will be named after an employee –
> but only first names will be used, and each name will be used only once.
> Prepare a list of unique first names.

Also a set. Key word is unique here, so because it needs only unique entries, set
is stil the best data type for this.

#### Problem 2C

> WTI decides that it only wants to use the most popular names for its toys.
> Count the number of employees who have each first name.

I would use two maps for this. The first map is to iterate through and find matching
firstnames (values) using lastnames (keys). Each time the value is the same for different
keys, you then increment a counter and add the count as the value and first name as the
key to the second map.

#### Problem 2D

> WTI acquires season tickets for the local lacrosse team, to be shared by
> employees. Create a waiting list for this popular sport.

Queue. First in, first out. That's the best data structure for fair treatment of people
when they're waiting in line anywhere.

### Problem 3

> For each of the four tasks above, specify which of the Java Collections
> Framework interfaces is best suited, and explain any differences in how
> you would use it compared to the OSU CSE component you chose to handle the task.

1. HashSet, and no there would be no real difference besides hashing the values.
2. Also hashset, and same condition as #1.
3. HashMap, and the main difference would be comparing hashes instead of raw string
values.
4. ArrayDeque. Since Deque can be used as either a FIFO or LIFO structure, I'd choose to
implement it as a FIFO, and implementing it as an array assigns customers unique UIDs, so
to speak, so it would be more of a QOL thing.

## Submission

If you have completed the assignment using this template, VS Code should
automatically convert the template to a PDF on save. If you're not automatically
getting a PDF, please reach out to the instructor. If you're in a rush to
submit, you may use one of the alternative strategies described in this
[Markdown to PDF guide][markdown-to-pdf-guide]. You may also consider printing
the raw markdown directly. However, do not make a habit of this as the graders
reserve the right to give a zero.

[hw34]: https://cse22x1.engineering.osu.edu/2231/assignments/homeworks/java-collections-framework1.html
[feedback-form]: https://forms.gle/qJ1gEM5N1r6X7Poy5
[markdown-to-pdf-guide]: https://therenegadecoder.com/blog/how-to-convert-markdown-to-a-pdf-3-quick-solutions/
