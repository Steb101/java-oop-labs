import java.util.*;

public class Sort {

    private static final int size = 10000;
    private static final double bound = 1000;

    private static double[] nums() {
        Random randInstance = new Random();
        double[] dataSet = randInstance.doubles(size, 0, bound).toArray();
        return dataSet;
    }

    private static List<Double> convertArrayToList(double[] dataSet) {
        List<Double> dataList = Arrays.stream(dataSet).collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        return dataList;
    }

    private static void measureSort(String sortMethod, Runnable sortingFunction) {
        long start = new Date().getTime();
        sortingFunction.run();
        long end = new Date().getTime();
        System.out.printf("Elapsed time for %s: %d ms%n", sortMethod, (end - start));
    }

    public static void main(String[] args) {

        measureSort("Arrays.parallelSort()", () -> Arrays.parallelSort(nums()));

        measureSort("Arrays.sort()", () -> Arrays.sort(nums()));

        List<Double> listForSorting = convertArrayToList(nums());
        measureSort("Collections.sort()", () -> Collections.sort(listForSorting));
    }
}