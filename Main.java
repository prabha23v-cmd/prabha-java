import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5 };
        int n = 3;
       for (int j = 0; j < n; j++) {

    int firstElement = arr[0];

    for (int i = 0; i < arr.length - 1; i++) {
        arr[i] = arr[i + 1];
    }

    arr[arr.length - 1] = firstElement;
      
            
        }

        System.out.println("Array after left rotation: " + Arrays.toString(arr));
    }
}