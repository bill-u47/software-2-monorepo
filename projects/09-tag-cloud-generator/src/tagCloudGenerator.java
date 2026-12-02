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

    /**
     * Returns a Map with the amount of words specified in {@code tagCount} and
     * their word counts from {@code in}
     *
     * @param in
     * @param tagCount
     * @return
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
