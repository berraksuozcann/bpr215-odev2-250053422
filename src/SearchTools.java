
public class SearchTools {

    public static int inspectedCount = 0;

    // Base case: Dizi sonuna ulaşıldığında 0 döndürülür.
    // Recursive case: Mevcut süreye sonraki elemanların toplamı eklenir.
    public static long totalSeconds(Runner[] runners, int index) {

        if (index >= runners.length) {
            return 0;
        }

        return runners[index].getFinishSeconds()
                + totalSeconds(runners, index + 1);
    }

    // Base case: Son elemana ulaşıldığında o koşucu döndürülür.
    // Recursive case: Mevcut koşucu ile sonraki koşucuların en hızlısı karşılaştırılır.
    public static Runner fastest(Runner[] runners, int index) {

        if (index == runners.length - 1) {
            return runners[index];
        }

        Runner fastestInRest = fastest(runners, index + 1);

        if (runners[index].compareTo(fastestInRest) < 0) {
            return runners[index];
        }

        return fastestInRest;
    }

    // Base case: Dizi sonuna ulaşıldığında 0 döndürülür.
    // Recursive case: Şehir eşleşirse 1 eklenir ve sonraki elemana geçilir.
    public static int countByCity(
            Runner[] runners, int index, String city) {

        if (index >= runners.length) {
            return 0;
        }

        int currentCount = 0;

        if (runners[index].getCity().equals(city)) {
            currentCount = 1;
        }

        return currentCount
                + countByCity(runners, index + 1, city);
    }

    // Base case: low high değerini geçerse aranan numara bulunamamıştır.
    // Recursive case: Arama aralığı middle değerinin sağına veya soluna daraltılır.
    public static int binarySearchByBib(
            Runner[] sortedByBib, int bib, int low, int high) {

        if (low > high) {
            return -1;
        }

        int middle = low + (high - low) / 2;

        inspectedCount++;

        int middleBib = sortedByBib[middle].getBibNumber();

        if (middleBib == bib) {
            return middle;
        }

        if (bib < middleBib) {
            return binarySearchByBib(
                    sortedByBib, bib, low, middle - 1);
        }

        return binarySearchByBib(
                sortedByBib, bib, middle + 1, high);
    }

    public static int linearSearchByName(
            Runner[] runners, String name) {

        for (int i = 0; i < runners.length; i++) {

            inspectedCount++;

            if (runners[i].getName().equals(name)) {
                return i;
            }
        }

        return -1;
    }
}

