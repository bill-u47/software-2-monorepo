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
 * @author Dennis Huang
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
     * {@code tagCount} words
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

        int limit = tagCount;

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

    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        //Placeholder objects to avoid imported libraries being deleted with each save
        Map<String, String> placeHolderMap = new Map1L<>();
        SortingMachine placeHolderSort = new SortingMachine1L<>(Comparator<int> order);
    }
}
