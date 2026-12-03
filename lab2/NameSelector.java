import java.util.*;

public class NameSelector {

    public static void main(String[] args) {

        List<String> students = readStudentsNames();
        String luckyStudent = pickRandomName(students);

        System.out.println("Congratulations, " + luckyStudent + ", you've won nothing !'");
    }

    private static List<String> readStudentsNames() {
        List<String> studentNames = new ArrayList<>();
        Scanner inputScanner = new Scanner(System.in);
        boolean isInputValid = false;

        while (!isInputValid) {
            System.out.println("Please, input names of the students:");
            String rawNames = inputScanner.nextLine();

            if (isValidInput(rawNames)) {
                studentNames = convertToNamesList(rawNames);
                isInputValid = true;
            } else {
                System.out.println("Invalid input. Please, input names using only letters and spaces.");
            }
        }

        return studentNames;
    }

    private static boolean isValidInput(String input) {
        return input.matches("^[a-zA-Z\\s]+$");
    }

    private static List<String> convertToNamesList(String rawNames) {
        return new ArrayList<>(Arrays.asList(rawNames.split("\\s+")));
    }

    private static String pickRandomName(List<String> names) {
        Random randomGenerator = new Random();
        int randomIndex = randomGenerator.nextInt(names.size());

        return names.get(randomIndex);
    }
}