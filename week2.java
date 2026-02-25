/*import java.util.Scanner;
    public class week2{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int a[]=new int[n];
            for(int i=1; i<n; i++){
                a[i]=sc.nextInt();}ne
                for(int i=1; i<n; i++){
                    System.out.println(a[i]);
                }
                int b=1;
                for(int i=1; i<n; i++){
                    b=b*a[i];

                }System.out.println(b); }
    }*******************************************************************************
    import java.util.Scanner;
    
    public class week2{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int firstdigit=0;
            int last=n%10;
            int temp=n;
            int digit=0;
            while(temp>0){
                firstdigit=temp;
                temp=temp/10;
                digit++;
            }System.out.println(digit);
int middlepart=(n%(int)Math.pow(10, digit-1))/10;
int swap=last*(int)Math.pow(10,digit-1)+middlepart*10+firstdigit;
            System.out.print(swap);
            }}******************************************************************************************
    //collatz
            import java.util.Scanner;
    
    public class week2{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            
                      while(n!=1){
                    System.out.print(" "+n);
                       
                    if(n%2==0){
                        n=n/2;
                    }
                   else
                        n=n*3+1;
                        
                    }System.out.print( " "+" 1"); 
              }
            }****************************************************************************
             //strong number
            import java.util.Scanner;
    
    public class week2{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int digit=0;
            int sum=0;
            int k=n;
            while(n>0){
                 int temp=1;
               digit=n%10;
               for(int i=1; i<=digit; i++){
                   temp=temp*i;
               }
               sum=sum+temp;
              n=n/10;
 }
 System.out.println(sum);
       if(sum==k){
        System.out.println("Strong number");
       }
       else 
       System.out.println("not");
}}********************************************************************************************
//spy number 
  import java.util.Scanner;
    
    public class week2{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int digit;
            int sum=0;
            int product=1;
            while(n>0){
                digit=n%10;
                sum=sum+digit;
                product=product*digit;
                n=n/10;
            }
                System.out.println(sum);
                System.out.println(product);
                if(sum==product){
                    System.out.println("Spy number");
                 }
                 else
                 System.out.println("not");
        }}****************************************************************************************
        //magic number
        import java.util.Scanner;
    
    public class week2{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int num=sc.nextInt();
            int sum=num;
            while(sum>9){
                int temp=sum; 
                sum=0;

                while(temp>0){
                    sum=sum+temp%10;
                    temp=temp/10;

                }System.out.println(sum);
            }
            if(sum==1){
                System.out.println("Magic number");
            }
            else
            System.out.println("not");
       }}******************************************************************************
//center digit of number
import java.util.Scanner;
  public class week2{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
            int n=sc.nextInt();
            int arr[]=new int[n];
            for(int i=0; i<n; i++){
                arr[i]=sc.nextInt();
            }
            for(int i=0; i<n; i++){
                if(i==n/2){
                    System.out.println(arr[i]);
                }
            }}}***************************************************
            //frequency digit of number
            import java.util.Scanner;
public class week2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int a[] = new int[n];

        // Input array elements
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        boolean visited[] = new boolean[n]; // to avoid counting same number twice

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue; // skip if already counted
            int count = 1;

            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) {
                    count++;
                    visited[j] = true; // mark as counted
                }
            }
            System.out.println("Number: " + a[i] + " -> " + count);
        }
    }
}*****************************************************************************

import java.util.Scanner;
public class week2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        String s = sc.nextLine();
        String rev="";
        for(int i=s.length()-1; i>=0; i--){
            rev=rev+s.charAt(i);
        } System.out.println( rev);
        if(s.equals(rev)){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not");
        }
    }}****************************************************************************
     import java.util.Scanner;
public class week2 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=n;
        int temp;
        int sum=0;
        while(n>0){
            temp=n%10;
            sum=sum+temp;
            n=n/10;
        }
        System.out.println(sum);
        if(k%sum==0){
            System.out.println("Harshed number");
        }
        else{
            System.out.print("not");
        }}
}********************************************************************
import java.util.Scanner;
import java.util.Arrays;

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int rot=sc.nextInt();
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
    }
        
        public class week2{
            int rot=sc.nextInt();
             int[] rotate(int[] x,int r){
                int i=0; int j=x.length-1;
                while(i<=r){
                if(i<x.length){ 
                   int temp=x[i];
                   x[i]=x[j];
                   x[j]=temp;
                }
                   i++;
                   j--;}
                   return x;
            }
        }**************************************************************************************
import java.util.Scanner;
public class week2 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        int i;
        for(i=0; i<a.length; i++){
            a[i]=sc.nextInt();
        }
        int count=0;
        for( i=0; i<a.length; i++){
            int flag=0;
            if(a[i]==1){
                flag++;
            }
            for(int j=2; j<a[i]; j++){
                if(a[i]%j==0){
                    flag++;
                    break;
                }
            }
            if(flag ==0){

                System.out.println(a[i]);
                count++;
            }
        }
        System.out.println(count);
                         }}*************************************************************************
import java.util.Scanner;
import java.util.Arrays;
public class week2 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
int a[]=new int[n]; 

for( int i=0; i<a.length; i++){
    a[i]=sc.nextInt();
}
System.out.println(Arrays.toString(a));
int k=a[0];

for( int j=1; j<a.length; j++){
    if(k<=a[j]){
        k=a[j];
    }
}System.out.println(k);
int smx=a[0];
for(int y=0; y<a.length; y++){
    if((a[y]>smx)&&(a[y]<k));
    smx=a[y];
}System.out.println(smx);
}}***********************************************************************************/
