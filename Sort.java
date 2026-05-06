import java.util.Arrays;

public class Sort {
    
    static int tukarAtauGeser = 0;

    public static int[] insertion(int[] list) {
        for (int i = 1; i < list.length; ++i) {
            int key = list[i];
            int k = i - 1;

            while (k >= 0 && list[k] < key) {
                list[k + 1] = list[k];
                k = k - 1;
            }
            list[k + 1] = key;
            tukarAtauGeser++;
        }
        return list;
    }

    public static int[] selection(int[] list) {
        for (int i = 0; i < list.length - 1; i++) {
            int minIndex = i;

            for (int k = i + 1; k < list.length; k++) {
                if (list[k] > list[minIndex])
                    minIndex = k;
            }

            int t = list[minIndex];
            list[minIndex] = list[i];
            list[i] = t;
            tukarAtauGeser++;
        }
        return list;
    }

    public static int[] bubble(int[] list) {
        for (int i = 0; i < list.length - 1; i++) {
            for (int k = i + 1; k < list.length; k++) {
                System.out.printf("%d:%d\n", list[k], list[i]);
                if (list[k] > list[i]) {
                    int t = list[i];
                    list[i] = list[k];
                    list[k] = t;
                    tukarAtauGeser++;
                }
            }
        }
        return list;
    }

    public static void main(String[] args) {
        int[] list = { 34, 72, 16, 47, 89, 50, 49, 32, 39, 5, 67, 56, 22, 91, 42, 
            25, 30, 68, 3, 31, 78, 28, 69, 100, 33, 97, 51, 88, 26, 71 };

        System.out.print("List: ");
        System.out.println(Arrays.toString(list));

        bubble(list);
        System.out.print("Bubble list: ");
        for (int i = 0; i < list.length; i++) {
            System.out.print(list[i] + ", ");
        }
        System.out.println();
        System.out.println("Jumlah menukar/menggeser elemen: " + tukarAtauGeser);
    }
}
