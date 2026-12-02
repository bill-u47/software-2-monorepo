# [Homework 33: WaitingLine Family Class Implementation][hw33]

- **Andrew Bilyeu**: <!-- TODO: fill with first and last name (e.g., Brutus Buckeye) -->
- **bilyeu.14**: <!-- TODO: fill with OSU dot number (e.g., buckeye.17) -->
- **11/19/26 @1:50pm EST**: <!-- TODO: fill out with due date and time (e.g., 10/17 @ 3:10 PM EST) -->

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

**This homework is necessary preparation for the lab.** Make sure you
type your answers in files you bring to the lab so that you will not
have to waste time entering your code during the lab.

### Problem 1

> For this homework, you will implement the WaitingLineSecondary class
> for the WaitingLine component family you worked on in the previous
> homework and lab. Starting from the class QueueSecondary, implement
> WaitingLineSecondary. WaitingLineSecondary should include implementation
> of the common methods: equals, hashCode, and toString, plus any enhanced
> methods you chose to include in your WaitingLine interface design. Note
> that there is no need to provide any methods beyond those needed to
> satisfy the requirements of the previous homework. In particular, you
> do not need to implement the Queue methods, unless you want to include
> any of them as part of WaitingLine. For this homework, turn in PDF print-outs
> of the WaitingLineSecondary.java file.

```java
public class WaitingLineSecondary<T> extends WaitingLine<T> {
    @Override
    public boolean equals(Object o) {
        boolean isEqual = false;
        if (this == o) {
            isEqual = true;
        }
        return isEqual;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this);
    }

    @Override
    public String toString() {
        String item = "'" + this.hashCode() "'";
    }
}
```

## Submission

If you have completed the assignment using this template, VS Code should
automatically convert the template to a PDF on save. If you're not automatically
getting a PDF, please reach out to the instructor. If you're in a rush to
submit, you may use one of the alternative strategies described in this
[Markdown to PDF guide][markdown-to-pdf-guide]. You may also consider printing
the raw markdown directly. However, do not make a habit of this as the graders
reserve the right to give a zero.

[hw33]: https://cse22x1.engineering.osu.edu/2231/assignments/homeworks/waiting-line-classes/waiting-line-classes.html
[feedback-form]: https://forms.gle/qJ1gEM5N1r6X7Poy5
[markdown-to-pdf-guide]: https://therenegadecoder.com/blog/how-to-convert-markdown-to-a-pdf-3-quick-solutions/
