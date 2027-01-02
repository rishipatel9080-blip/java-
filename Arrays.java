import java.util.*;
public class Arrays {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[5];
        int product=1;
        for(int i=0;i< arr.length;i++){
            System.out.println("enter value for index : "+i);
            arr[i]=sc.nextInt();

        }
        System.out.print("array : [ ");
        for(int val:arr){
            System.out.print(val+" ");
        }
        System.out.println("]");
        for(int i=0;i<arr.length;i++){
            int value=arr[i];
            product=product*value;

        }
        System.out.println("product of elements = "+product);
    }
}
