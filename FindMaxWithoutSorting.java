public class FindMaxWithoutSorting {
    static int findMax(int[] arr, int n){
        boolean[] vis = new boolean[arr.length];
        if(n > arr.length || n < 0){
            return -1;
        }
         
    }
    public static void main(String[] args) {
        int[] arr = { 5, 2, 1, 6, 7, 11 };
        int n = 2;
        int index = 0;
        int max = arr[0];
        int result = -1;
        for (int i = 0; i < n; i++) {
            index = 0;
            max = arr[0];
            for (int j = 0; j < arr.length; j++) {
                if (arr[j] > max) {
                    max = arr[j];
                    index = j;
                }
                if (j == arr.length - 1) {
                    arr[index] = 0;
                    result = max;
                }
            }

        }
        System.out.println("The " + n + " biggest number is : " + result);
    }
}
