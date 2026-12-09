import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * Program that generates a tag/word cloud from a given input text
 *
 * @author Andrew Bilyeu, Dennis Huang
 */
public final class JavaTagCloudJCF {
    /**
     * Set of separators
     * 
     * @returns a set of characters that are separators
     */

    private static final Set<Character> SEPARATORS = Set.of(',', '.', ':', ';',
            '!', '?', '"', '\'', '`', '(', ')', '[', ']', '-', '_', '/', '\\',
            '*', ' ', '\t', '\n', '\r');
    /**
     * min css font size is 11.
     */
    private static final int MIN_FONT = 11;

    /**
     * max css font size is 48.
     */
    private static final int MAX_FONT = 48;

    /**
     * private constructor so nothing else can instantiate the class.
     */
    private void TagCloudGenerator() {
    }

    /**
     * Counts every word in the input, ignoring case.
     *
     * @param reader
     *            open reader for the input text file
     * @return map from each lowercase word to its number of occurrences
     * @throws IOException
     *             if reading from the file fails
     * @requires reader is open
     * @ensures countWords contains no separator characters in any key
     */
    private static Map<String, Integer> countWords(BufferedReader reader)
            throws IOException {
        Map<String, Integer> counts = new HashMap<>();
        String line = reader.readLine();
        while (line != null) {
            StringBuilder word = new StringBuilder();
            for (char c : line.toCharArray()) {
                if (SEPARATORS.contains(c)) {
                    recordWord(counts, word);
                } else {
                    word.append(c);
                }
            }
            recordWord(counts, word);
            line = reader.readLine();
        }
        return counts;
    }

    /**
     * Adds the current word, if any, to the counts and empties the builder.
     *
     * @param counts
     *            word counts to update
     * @param word
     *            characters of the current word
     * @updates counts
     * @clears word
     */
    private static void recordWord(Map<String, Integer> counts,
            StringBuilder word) {
        if (word.length() > 0) {
            counts.merge(word.toString().toLowerCase(), 1, Integer::sum);
            word.setLength(0);
        }
    }

    /**
     * Selects the n most frequent words, breaking ties alphabetically.
     *
     * @param counts
     *            map from each word to its count
     * @param n
     *            number of words to select
     * @return the selected entries in alphabetical order
     * @requires 0 < n <= counts.size()
     * @ensures topWords has exactly n entries
     */
    private static List<Map.Entry<String, Integer>> topWords(
            Map<String, Integer> counts, int n) {
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(
                counts.entrySet());
        entries.sort(Map.Entry
                .<String, Integer>comparingByValue(Comparator.reverseOrder())
                .thenComparing(Map.Entry.comparingByKey()));
        List<Map.Entry<String, Integer>> top = new ArrayList<>(
                entries.subList(0, n));
        top.sort(Map.Entry.comparingByKey());
        return top;
    }

    /**
     * Scales a word count to a CSS font class number.
     *
     * @param count
     *            count of the word
     * @param min
     *            smallest count among the displayed words
     * @param max
     *            largest count among the displayed words
     * @return a value from 11 to 48
     * @requires min <= count <= max
     */
    private static int fontSize(int count, int min, int max) {
        int size = MIN_FONT;
        if (max > min) {
            size += (MAX_FONT - MIN_FONT) * (count - min) / (max - min);
        }
        return size;
    }

    /**
     * Escapes the characters that have special meaning in HTML text.
     *
     * @param text
     *            text to escape
     * @return the escaped text
     */
    private static String escapeHtml(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">",
                "&gt;");
    }

    /**
     * Writes the complete tag cloud HTML document.
     *
     * @param out
     *            writer for the output file
     * @param source
     *            path of the input file, shown in the title
     * @param words
     *            words and counts, in display order
     * @requires out is open
     * @ensures a well-formed HTML document is written to out
     */
    private static void writePage(PrintWriter out, String source,
            List<Map.Entry<String, Integer>> words) {
        IntSummaryStatistics stats = words.stream()
                .mapToInt(Map.Entry::getValue).summaryStatistics();
        String title = "Top " + words.size() + " words in "
                + escapeHtml(source);

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset=\"utf-8\">");
        out.println("<title>" + title + "</title>");
        out.println("<link rel=\"stylesheet\" type=\"text/css\" "
                + "href=\"http://web.cse.ohio-state.edu/software/2231/web-sw2/"
                + "assignments/projects/tag-cloud-generator/data/tagcloud.css\">");
        out.println("<link rel=\"stylesheet\" type=\"text/css\" "
                + "href=\"tagcloud.css\">");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>" + title + "</h2>");
        out.println("<hr>");
        out.println("<div class=\"cdiv\">");
        out.println("<p class=\"cbox\">");
        for (Map.Entry<String, Integer> entry : words) {
            out.printf(
                    "<span style=\"cursor:default\" class=\"f%d\" "
                            + "title=\"count: %d\">%s</span>%n",
                    fontSize(entry.getValue(), stats.getMin(), stats.getMax()),
                    entry.getValue(), escapeHtml(entry.getKey()));
        }
        out.println("</p>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    /**
     * Prompts until the user enters a positive integer.
     *
     * @param in
     *            scanner reading user input
     * @return the integer entered
     * @ensures readPositiveInt > 0
     */
    private static int readPositiveInt(Scanner in) {
        int value = 0;
        while (value <= 0) {
            System.out.print("Enter a positive number of words to display: ");
            try {
                value = Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("That is not a valid integer.");
            }
        }
        return value;
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            System.out.print("Enter the input text file path: ");
            String input = in.nextLine();
            System.out.print("Enter the output HTML file path: ");
            String output = in.nextLine();
            int n = readPositiveInt(in);

            Map<String, Integer> counts;
            try (BufferedReader reader = new BufferedReader(
                    new FileReader(input))) {
                counts = countWords(reader);
            } catch (IOException e) {
                System.err.println("Could not read file: " + e.getMessage());
                return;
            }

            if (n > counts.size()) {
                System.err.println("The file only has " + counts.size()
                        + " unique words.");
                return;
            }

            try (PrintWriter out = new PrintWriter(
                    Files.newBufferedWriter(Paths.get(output)))) {
                writePage(out, input, topWords(counts, n));
                if (out.checkError()) {
                    System.err.println("Error while writing the output file.");
                }
            } catch (IOException e) {
                System.err.println("Could not write file: " + e.getMessage());
            }
        }
    }
}