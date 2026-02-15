package dsa.array;
// second largest number in array
public class question2 {
    static int first;
    static int second;

    public static void main(String[] args) {
        first = Integer.MIN_VALUE;
        second = Integer.MIN_VALUE;
        int[] arr = {-1,5,4,9,-5,2};
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>first){
                second = first; //important line
                first = arr[i];
            }
            else if (arr[i]<first && second<arr[i]) {
                second = arr[i];

            }
        }

        System.out.println(first + " " + second);



    }
}

//public class question2 {
//
//    int first;
//    int second;
//
//    public void findSecondLargest(int[] arr) {
//
//        first = Integer.MIN_VALUE;
//        second = Integer.MIN_VALUE;
//
//        for (int i = 0; i < arr.length; i++) {
//
//            if (arr[i] > first) {
//                second = first;
//                first = arr[i];
//            }
//            else if (arr[i] > second && arr[i] != first) {
//                second = arr[i];
//            }
//        }
//
//        System.out.println("Second Largest: " + second);
//    }
//
//    public static void main(String[] args) {
//
//        question2 obj = new question2();   // create object
//
//        int[] arr = {-1,5,4,9,-5,2};
//
//        obj.findSecondLargest(arr);   // call method using object
//    }
//}
