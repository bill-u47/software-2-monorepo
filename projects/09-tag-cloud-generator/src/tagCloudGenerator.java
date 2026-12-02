import java.util.Comparator;

import components.map.Map;
import components.map.Map1L;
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

    private String separators = " \t\n\r,-.!?[]';:/()";

    //Comparator object for alphabetical ordering
    private static final class StringLT implements Comparator<String> {
        @Override
        public int compare(String o1, String o2) {
            return o1.compareToIgnoreCase(o2);
        }
    }

    /**
     * Returns a Map with the amount of words specified in {@code tagCount} and
     * their word counts from {@code in}
     *
     * @param in
     *            The input file
     * @param tagCount
     *            The specified number of tags
     * @return Map of the words with the highest word counts from {@code in}
     *
     * @requires
     */
    private static Map<String, Integer> readFile(SimpleReader in,
            int tagCount) {

        return null;
    }

    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        //Placeholder objects to avoid imported libraries being deleted with each save
        Map<String, String> placeHolderMap = new Map1L<>();
        SortingMachine placeHolderSort = new SortingMachine1L<>(Comparator<int> order);
    }
}
