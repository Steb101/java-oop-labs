package labs.lab4;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.List;

public class Roster {
    public static List<String> getRoster(String text) {
        List<String> classes =null;
        if (!text.endsWith(".txt")) {
            System.out.println("Please provide the correct text file.");
            System.exit(0);
        }
        try {
            classes = Files.readAllLines(Paths.get(text));

        }catch (IOException e) {
            System.out.println("Error, please make sure this is a file a text and you provided the right path.");
        }
        return classes;
    }
}