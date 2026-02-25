import java .util.Scanner;
public class bc {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i;
        for( i=1; i<=n;  i++){
            if(i==5){
                break;
            }System.out.println(i);
        }
        System.out.println();
        for(i=1; i<=n; i++){
            if(i==3){
                continue;
            }System.out.println(i);
        }
    }

    
}
