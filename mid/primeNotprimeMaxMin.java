// This Programme is Solved By Ridwan Ahmed{315241092}
// prime not prime max and min
import java.util.Scanner;
public class primeNotprimeMaxMin {
    public static boolean isprime(int n){
        if(n<=1) return false;
        for(int i= 2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
 }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size pf array");
        int size = sc.nextInt();
        int[] arr= new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int max= arr[0];
        int min = arr[0];
     for(int i=0;i<size;i++){
        if(arr[i] > max ){
            max= arr[i];
        }
        if(arr[i]<min){
            min= arr[i];
        }
    }
        System.out.println("max is :"+max);
        System.out.println("min is :"+min);
   for(int i=0;i<size;i++)
{
    if(isprime(arr[i])){
        System.out.println(arr[i]+" " +"Prime");
    }
    else{
        System.out.println(arr[i]+" "+ "not prime");
    }
}

    }
}