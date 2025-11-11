package Recursion;

public class Arraysortedornot {
    public static void main(String[] args) {
        int[] arr={10,20,30,45};
        check(arr.length-1,arr);
    }
    static void check(int n,int[] arr){
        //base case
if(n==0){
    System.out.println("sorted");
    return;
}
        //recursive case
        if(arr[n] < arr[n-1]){
            System.out.println("Not sorted");
            return;
        }
        check(n-1, arr);
    }
}
