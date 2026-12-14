
import java.util.Arrays;

public class Main {

    private static final long STUDENT_NUMBER = 250053422L;

    public static void main(String[] args) {

        System.out.println("BPR215 Ödev 2 | Berrak Su Özcan | 250053422");

        // 1. 1000 KOSUCU URETME
        Runner[] runners = RunnerGenerator.generate(1000, STUDENT_NUMBER);

        System.out.println("\n--- ILK 5 KOSUCU ---");

        for (int i = 0; i < 5; i++) {
            System.out.println(runners[i]);
        }

        // 2. RECURSION DENEYLERI
        System.out.println("\n--- RECURSION DENEYLERI ---");

        long total = SearchTools.totalSeconds(runners, 0);

        int average = (int) (total / runners.length);

        Runner fastestRunner = SearchTools.fastest(runners, 0);

        int alanyaCount = SearchTools.countByCity(
                runners, 0, "Alanya"
        );

        System.out.println("Toplam sure (saniye): " + total);
        System.out.println("Ortalama sure (saniye): " + average);
        System.out.println("En hizli kosucu: " + fastestRunner);
        System.out.println("Alanya kosucu sayisi: " + alanyaCount);

        // 3. ARAMA DENEYLERI
        System.out.println("\n--- ARAMA DENEYLERI ---");

        SearchTools.inspectedCount = 0;

        int existingBib = 1500;

        int existingResult = SearchTools.binarySearchByBib(
                runners, existingBib, 0, runners.length - 1
        );

        System.out.println("Var olan bib: " + existingBib);
        System.out.println("Bulunan indeks: " + existingResult);
        System.out.println("Incelenen eleman: "
                + SearchTools.inspectedCount);

        SearchTools.inspectedCount = 0;

        int missingBib = 9999;

        int missingResult = SearchTools.binarySearchByBib(
                runners, missingBib, 0, runners.length - 1
        );

        System.out.println("\nOlmayan bib: " + missingBib);
        System.out.println("Bulunan indeks: " + missingResult);
        System.out.println("Incelenen eleman: "
                + SearchTools.inspectedCount);

        String lastRunnerName = runners[runners.length - 1].getName();

        SearchTools.inspectedCount = 0;

        int nameResult = SearchTools.linearSearchByName(
                runners, lastRunnerName
        );

        System.out.println("\nAranan isim: " + lastRunnerName);
        System.out.println("Bulunan indeks: " + nameResult);
        System.out.println("Incelenen eleman: "
                + SearchTools.inspectedCount);

        SearchTools.inspectedCount = 0;

        int absentNameResult = SearchTools.linearSearchByName(
                runners, "Ali Veli"
        );

        System.out.println("\nOlmayan isim: Ali Veli");
        System.out.println("Bulunan indeks: " + absentNameResult);
        System.out.println("Incelenen eleman: "
                + SearchTools.inspectedCount);

        // IKILI ARAMA IZLEME TABLOSU
        System.out.println("\n--- IKILI ARAMA IZLEME TABLOSU ---");

        printBinarySearchTrace(runners, existingBib);

        // 4. SIRALAMA DENEYLERI
        System.out.println("\n--- SIRALAMA DENEYLERI ---");

        int[] sizes = {100, 1000, 10000};

        System.out.println(
                "Kosucu Sayisi\tAlgoritma\tKarsilastirma\tSure (ms)\tDogrulama"
        );

        for (int size : sizes) {

            Runner[] data = RunnerGenerator.generate(
                    size, STUDENT_NUMBER
            );

            // SELECTION SORT
            Runner[] selectionCopy = data.clone();

            Sorter.comparisonCount = 0;

            long start = System.nanoTime();

            Sorter.selectionSort(selectionCopy);

            double selectionTime =
                    (System.nanoTime() - start) / 1_000_000.0;

            long selectionComparisons = Sorter.comparisonCount;

            // INSERTION SORT
            Runner[] insertionCopy = data.clone();

            Sorter.comparisonCount = 0;

            start = System.nanoTime();

            Sorter.insertionSort(insertionCopy);

            double insertionTime =
                    (System.nanoTime() - start) / 1_000_000.0;

            long insertionComparisons = Sorter.comparisonCount;

            // MERGE SORT
            Sorter.comparisonCount = 0;

            start = System.nanoTime();

            Runner[] mergeCopy = Sorter.mergeSort(data);

            double mergeTime =
                    (System.nanoTime() - start) / 1_000_000.0;

            long mergeComparisons = Sorter.comparisonCount;

            // ARRAYS.SORT ILE DOGRULAMA
            Runner[] expected = data.clone();

            Arrays.sort(expected);

            boolean selectionCorrect =
                    isCorrect(selectionCopy, expected);

            boolean insertionCorrect =
                    isCorrect(insertionCopy, expected);

            boolean mergeCorrect =
                    isCorrect(mergeCopy, expected);

            System.out.println(
                    size + "\tSelection Sort\t"
                            + selectionComparisons + "\t"
                            + selectionTime + "\t"
                            + (selectionCorrect ? "dogru" : "hatali")
            );

            System.out.println(
                    size + "\tInsertion Sort\t"
                            + insertionComparisons + "\t"
                            + insertionTime + "\t"
                            + (insertionCorrect ? "dogru" : "hatali")
            );

            System.out.println(
                    size + "\tMerge Sort\t"
                            + mergeComparisons + "\t"
                            + mergeTime + "\t"
                            + (mergeCorrect ? "dogru" : "hatali")
            );
        }

        // 5. KARARLILIK DENEYI
        System.out.println("\n--- KARARLILIK DENEYI ---");

        Runner[] stabilityRunners = {
                new Runner(1001, "Ali", "Alanya", 12000),
                new Runner(1002, "Banu", "Konya", 11000),
                new Runner(1003, "Cem", "Alanya", 12000),
                new Runner(1004, "Duru", "İzmir", 10500),
                new Runner(1005, "Eda", "Antalya", 11000),
                new Runner(1006, "Fatih", "Ankara", 12000),
                new Runner(1007, "Gül", "Manavgat", 10500),
                new Runner(1008, "Hakan", "Alanya", 11000)
        };

        Runner[] selectionStability = stabilityRunners.clone();

        Sorter.comparisonCount = 0;
        Sorter.selectionSort(selectionStability);

        System.out.println("\nSelection Sort sonucu:");

        for (Runner runner : selectionStability) {
            System.out.println(runner);
        }

        Runner[] insertionStability = stabilityRunners.clone();

        Sorter.comparisonCount = 0;
        Sorter.insertionSort(insertionStability);

        System.out.println("\nInsertion Sort sonucu:");

        for (Runner runner : insertionStability) {
            System.out.println(runner);
        }

        // 6. 100000 KOSUCU RECURSION DENEYI
        // Bu deneyi bir kez calistirdiktan sonra yorum satirinda birakin.

        /*
        Runner[] largeRunners = RunnerGenerator.generate(
                100000, STUDENT_NUMBER
        );

        System.out.println("\n--- 100000 KOSUCU DENEYI ---");

        long largeTotal = SearchTools.totalSeconds(
                largeRunners, 0
        );

        System.out.println("Toplam sure: " + largeTotal);
        */

    }

    private static boolean isCorrect(
            Runner[] actual, Runner[] expected) {

        if (actual.length != expected.length) {
            return false;
        }

        for (int i = 0; i < actual.length; i++) {

            if (actual[i].getFinishSeconds()
                    != expected[i].getFinishSeconds()) {
                return false;
            }
        }

        return true;
    }

    private static void printBinarySearchTrace(
            Runner[] runners, int bib) {

        int low = 0;
        int high = runners.length - 1;

        System.out.println("Adim\tLow\tHigh\tMiddle\tBib");

        int step = 1;

        while (low <= high) {

            int middle = low + (high - low) / 2;

            System.out.println(
                    step + "\t" + low + "\t" + high + "\t"
                            + middle + "\t"
                            + runners[middle].getBibNumber()
            );

            int middleBib = runners[middle].getBibNumber();

            if (middleBib == bib) {
                break;
            }

            if (bib < middleBib) {
                high = middle - 1;
            } else {
                low = middle + 1;
            }

            step++;
        }
    }
}
