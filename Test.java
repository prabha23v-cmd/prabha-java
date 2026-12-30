public class Test {
    static int[] arr = {1, 2, 3, 4, 5};
    static int i = 0;

    public static void main(String[] args) throws InterruptedException { // jvm called main method
        System.out.println(arr[i]);
        Test.i++;
        Thread.sleep(1000);
        if(i<=4) {
            Test.main(args);
        }
    }


}
