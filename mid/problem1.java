//[1,10,15,7,9,13] Find even, odd,prime number
// This Programme is Solved By Ridwan Ahmed{315241092}

import java.util.Scanner;
public class problem1 {
    public static boolean  isprime(int n){
        if(n<=1) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
       int[] arr = new int[size];
        for(int i=0;i<size;i++ ){
             arr[i] = sc.nextInt();
        }
       
        for(int i=0;i<size;i++){
            if( arr[i] % 2 ==0){
                System.out.println(arr[i]+"even");
            }
            else{
                System.out.println(arr[i]+"odd");
            }
            
        }
        for(int i=0;i<size;i++){
            if(isprime(arr[i])){
                System.out.println(arr[i] +"prime");
            }
            else{
                System.out.println(arr[i]+ "Not prime");
            }
        }
    }
}