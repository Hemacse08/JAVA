import java.util.Scanner;
public class neon {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n= sc.nextInt();
    int d=0;
    int sum=0;
    int b=n*n;

    while(b>0){
        d=b%10;
        sum=d+sum;
        b=b/10;
    }System.out.println(sum);
    
if(sum==n){
    System.out.println("neon");}
    else
    System.out.println("not neon");
}

    
}
    

