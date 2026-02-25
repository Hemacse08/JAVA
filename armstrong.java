import java.util.Scanner;
public class armstrong {
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    int sum=0;
    int a;
    int d;
    int c=num;
    while(num>0){
        a=num%10;
     d=a*a*a;
        sum=sum+d;
    num=num/10;

    }System.out.println(sum);
    if(c==sum){
        System.out.println("armstrong number"+sum);
    }
    else 
    System.out.println("not armstrong number "+sum);
}
    
}
