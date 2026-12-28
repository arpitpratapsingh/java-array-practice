public class FillingMaxAndMinAlternative{
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6};
        int[] newArr = new int[arr.length];
        int left = 0;
        int right = arr.length-1;
        int count = 0;
        while(left<=right){
            if(count % 2 == 0){
                newArr[count] = arr[right];
                right--;
            }else{
                newArr[count] = arr[left];
                left++;
            }
            count++; 
        }
        for (int i : newArr) {
            System.out.print(i+" ");
        }
    }
}