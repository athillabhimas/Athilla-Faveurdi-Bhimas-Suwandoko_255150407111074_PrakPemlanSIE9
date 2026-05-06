public class Search {

    static int checkLinear = 0;
    static int checkBinary = 0;
    
    public static int linearSearch(int[] arr, int search) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == search) return i;
            checkLinear++;
        }
        return -1;
    }

    public static int binarySearch(int[] arr, int search ) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == search) return mid;
            if (arr[mid] < search) low = mid + 1;
            else high = mid - 1;
            checkBinary++;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 16, 22, 25, 26, 28, 30, 31, 32, 33, 34, 39, 42, 
            47, 49, 50, 51, 56, 67, 68, 69, 71, 72, 78, 88, 89, 91, 97, 100};

        int linearIndex = linearSearch(arr, 101);
        System.out.println("Hasil pencarian menggunakan linearSearch: " + linearIndex);
        System.out.println("Jumlah pemeriksaan/pencarian elemen: " + checkLinear);

        int binaryIndex = binarySearch(arr, 101);
        System.out.println("Hasil pencarian menggunakan binarySearch: " + binaryIndex);
        System.out.println("Jumlah pemeriksaan/pencarian elemen: " + checkBinary);
    }

}
