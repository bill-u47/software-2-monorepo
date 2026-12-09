import java.util.Comparator;

import components.map.Map;
import components.map.Map1L;
import components.queue.Queue;
import components.queue.Queue1L;
import components.set.Set;
import components.set.Set1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.sortingmachine.SortingMachine;
import components.sortingmachine.SortingMachine1L;

/**
 * Program that generates a tag/word cloud from a given input text
 *
 * @author Dennis Huang, Andrew Bilyeu
 */
public final class tagCloudGenerator {

    /**
     * Private constructor to avoid class being instantiated.
     */
    private tagCloudGenerator() {
    }

    //The given string of separators
    private static final String separatorStr = " \t\n\r,-.!?[]';:/()";

    //Comparator object for sorting by count
    private static final class CountLT
            implements Comparator<Map.Pair<String, Integer>> {
        @Override
        public int compare(Map.Pair<String, Integer> o1,
                Map.Pair<String, Integer> o2) {
            int result = o2.value().compareTo(o1.value());

            return result;
        }
    }

    //Comparator object for sorting by alphabetical order
    private static final class WordLT
            implements Comparator<Map.Pair<String, Integer>> {
        @Override
        public int compare(Map.Pair<String, Integer> o1,
                Map.Pair<String, Integer> o2) {
            int result = o1.key().compareToIgnoreCase(o2.key());
            if (result == 0) {
                result = o1.key().compareTo(o2.key());
            }
            return result;
        }
    }

    /**
     * Returns the first word that doesn't include characters from
     * {@code separators} or the longest string consisting of only characters
     * from {@code separators}
     *
     * @param text
     *            The text to process
     * @param position
     *            The starting index
     * @param separators
     *            Set of separator characters
     * @return The first word or string of separators
     */
    private static String nextWordOrSeparator(String text, int position,
            Set<Character> separators) {

        boolean isSeparator = separators.contains(text.charAt(position));
        int end = position + 1;

        while (end < text.length()
                && separators.contains(text.charAt(end)) == isSeparator) {
            end++;
        }

        return text.substring(position, end);
    }

    /**
     * Returns a Map of all the words in {@code fileIn} and their word counts
     *
     * @param in
     *            The input file
     * @return Map of all the words and their word counts from {@code in}
     *
     * @requires fileIn.isOpen();
     */
    private static Map<String, Integer> getWordCount(SimpleReader fileIn) {

        Map<String, Integer> tags = new Map1L<>();

        //Converts the given string into a set for easier comparison and processing
        Set<Character> separators = new Set1L<>();
        for (int i = 0; i < separatorStr.length(); i++) {

            char separator = separatorStr.charAt(i);

            if (!separators.contains(separator)) {
                separators.add(separator);
            }
        }

        while (!fileIn.atEOS()) {
            String currentLine = fileIn.nextLine();
            int position = 0;

            while (position < currentLine.length()) {
                String token = nextWordOrSeparator(currentLine, position,
                        separators);

                if (!separators.contains(token.charAt(0))) {
                    String word = token.toLowerCase();

                    if (tags.hasKey(word)) {
                        tags.replaceValue(word, tags.value(word) + 1);
                    } else {
                        tags.add(word, 1);
                    }
                }
                position += token.length();
            }
        }

        return tags;
    }

    /**
     * Reduces {@code wordCounts} so that it only includes the top
     * {@code tagCount} words.
     *
     * @param wordCounts
     *            The map of words to be reduced
     * @param tagCount
     *            The amount of words to reduce to
     * @updates wordCounts
     */
    private static void getTopWords(Map<String, Integer> wordCounts,
            int tagCount) {

        SortingMachine<Map.Pair<String, Integer>> sorter = new SortingMachine1L<>(
                new CountLT());

        while (wordCounts.size() > 0) {
            sorter.add(wordCounts.removeAny());
        }

        sorter.changeToExtractionMode();

        int limit = Math.min(tagCount, sorter.size());

        for (int i = 0; i < limit; i++) {
            Map.Pair<String, Integer> topWord = sorter.removeFirst();
            wordCounts.add(topWord.key(), topWord.value());
        }

    }

    /**
     * Sorts the words in {@code wordCounts} by alphabetical order and returns
     * it in as a queue of Map.Pair
     *
     * @param wordCounts
     *            The map of words to sort
     * @clears wordCounts
     * @return Queue of words sorted alphabetically
     */
    private static Queue<Map.Pair<String, Integer>> sortWords(
            Map<String, Integer> wordCounts) {
        SortingMachine<Map.Pair<String, Integer>> sorter = new SortingMachine1L<>(
                new WordLT());
        Queue<Map.Pair<String, Integer>> sortedWords = new Queue1L<>();

        while (wordCounts.size() > 0) {
            sorter.add(wordCounts.removeAny());
        }

        sorter.changeToExtractionMode();

        while (sorter.size() > 0) {
            sortedWords.enqueue(sorter.removeFirst());
        }

        return sortedWords;
    }

    private static void printHeader(SimpleWriter html, String path, int n) {
        String title = "Top " + n + " words in " + path;

        html.println("<!DOCTYPE html>");
        html.println("<html>");
        html.println("<head>");
        html.println("<title>" + title + "</title>");
        html.println("<style>");
        //again, css font starts at f11 and goes to 48.
        for (int size = 11; size <= 48; size++) {
            html.println(".f" + size + " { font-size: " + size + "px; }");
        }
        html.println("</style>");
        html.println("</head>");
        html.println("<body>");
        html.println("<h2>" + title + "</h2>");
        html.println("<hr>");
        html.println("<div class=\"cdiv\">");
        html.println("<p class=\"cbox\">");
    }

    /**
     * @clears words
     * @param html
     *            A {@code SortingMachine} to retrieve our correctly ordered
     *            words from.
     * @param max
     *            Integer value for the most frequented word from "N" words.
     * @param min
     *            Integer value for the least frequented word from "N" words.
     * @param words
     *            The words
     * @clears s
     * @requires {@code SimpleWriter} html is a valid path to write to.
     * @ensures The output shall be a single well-formed HTML file displaying
     *          the name of the input file in a heading followed by a tag cloud
     *          of the N words with the highest count in the input. The words
     *          shall appear in alphabetical order
     *
     *          I copied that from the website - Andrew
     */
    private static void printWordCount(SimpleWriter html,
            Queue<Map.Pair<String, Integer>> words, int max, int min) {

        int diff = max - min;

        for (Map.Pair<String, Integer> pair : words) {
            int wordSize = pair.value() - min;

            html.print("<span style=\"cursor:default\" class=\"f"
                    + getWordSize(diff, wordSize) + "\" title=\"count: "
                    + pair.value() + "\">" + pair.key() + "</span>" + " ");
        }
    }

    /**
     * Calculates the CSS font size for a word.
     *
     * @param diff
     *            difference between the largest and smallest counts
     * @param wordSize
     *            this word's count minus the smallest count
     * @requires diff >= 0 and wordSize >= 0
     * @return the font size for the word
     */
    private static int getWordSize(int diff, int wordSize) {
        final int minFont = 11; // CSS font sizes start at f11, hence the 11
        final int fontRange = 37; // f48 - f11
        if (diff == 0) {
            return minFont;
        }
        int scale = (fontRange * wordSize) / diff;
        return scale + minFont;
    }

    private static void closeHTML(SimpleWriter html) {
        html.println("</p>");
        html.println("</div>");
        html.println("</body>");
        html.println("</html>");
    }

    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        out.print("Enter an absolute path to the input text file: ");
        String path = in.nextLine();
        while (!path.endsWith(".txt")) {
            out.print("File must end in .txt. Try again: ");
            path = in.nextLine();
        }

        out.print("Enter an absolute path to the output html file: ");
        String output = in.nextLine();
        while (!output.endsWith(".html")) {
            out.print("File must end in .html. Try again: ");
            output = in.nextLine();
        }

        int n = 0;
        while (n <= 0) {
            out.print(
                    "Enter a positive integer N (number of words to display): ");
            try {
                n = Integer.parseInt(in.nextLine());
            } catch (NumberFormatException e) {
                out.println("That is not a number.");
            }
        }

        try {
            SimpleReader file = new SimpleReader1L(path);
            SimpleWriter html = new SimpleWriter1L(output);

            Map<String, Integer> wordCount = getWordCount(file);
            getTopWords(wordCount, n);
            Queue<Map.Pair<String, Integer>> sortedWords = sortWords(wordCount);

            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            for (Map.Pair<String, Integer> pair : sortedWords) {
                if (pair.value() > max) {
                    max = pair.value();
                }
                if (pair.value() < min) {
                    min = pair.value();
                }
            }

            printHeader(html, path, n);
            printWordCount(html, sortedWords, max, min);
            closeHTML(html);

            file.close();
            html.close();
        } catch (AssertionError e) {
            out.println("Error: could not open the file. " + e.getMessage());
        }

        in.close();
        out.close();
    }
}