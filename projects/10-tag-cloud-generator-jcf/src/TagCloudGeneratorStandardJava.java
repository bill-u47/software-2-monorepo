import java.io.FileReader;
import java.io.FileWriter;

public final class TagCloudGeneratorStandardJava {

    /**
     * Private constructor to avoid class being instantiated.
     */
    private TagCloudGeneratorStandardJava() {
    }

    public static void main(String[] args) {
        String fileName = "alice.txt";
        String outFile = "example.txt";

        FileReader in = new FileReader(fileName);
        FileWriter out = new FileWriter(outFile);
    }

}
