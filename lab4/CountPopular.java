import java.nio.file.Files;
import java.io.*;
import java.nio.file.Paths;
import java.util.stream.Collectors;

public class CountPopular {
    public static void main(String[] line) {
        int len = line.length;
        if (len < 2) {
            System.out.println("please try again, Example: 'input.txt output.txt' ");
            return;
        }


        try {
            String input = line[0];
            String output = line[1];
            String info = Files.lines(Paths.get(input)).collect(Collectors.joining(System.lineSeparator()));
            String[] words = info.split("\\s+");

            int count = counter(words);

            try (PrintWriter data = new PrintWriter(Files.newBufferedWriter(Paths.get(output)))) {
                data.println("word count: " + count);
                System.out.println("word count: " + count);
            }

        } catch (IOException e) {
            System.out.println("Error with files");
        }
    }

    private static int counter(String[] info) {
        int count = 0;
        for (String word : info) {
            if (word.equals("popular")) {
                count++;
            }
        }
        return count;
    }
}