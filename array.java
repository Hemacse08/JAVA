/*import java.util.Scanner;
public class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.print("enter the number");
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
System.out.print("enter the number");
         for(int i=0; i<size; i++){
            System.out.println(arr[i]);
         }


        
    }


}
import java.util.Scanner;
public class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
            
        }
        for(int a:arr){
            System.out.println(a);}
    }}

import java.util.Scanner;
import java.util.Arrays;
public class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
            
            
        }
        System.out.print(Arrays.toString(arr));

    }
}
import java.util.Scanner;

public class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
            }
             for(int i=size-1; i>=0; i--){
             System.out.println(arr[i]);

             }
    }}
    import java.util.Scanner;

public class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        int sum=0;
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
            }
             for(int i=0; i<size; i++){
                sum=sum+arr[i];
                

             }System.out.println(sum);
            }}

             import java.util.Scanner;

public class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        int product=1;
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
            }
             for(int i=0; i<size; i++){
            product=product*arr[i];
                

             }System.out.println(product);
            }}
             import java.util.Scanner;

public class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        int min=Integer.MAX_VALUE;
        
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
            }
             for(int i=0; i<size; i++){
                if(min>arr[i])
                min=arr[i];                


             }System.out.println(min);
            }}
               import java.util.Scanner;

public class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        int max=Integer.MIN_VALUE;
        
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
            }
             for(int i=0; i<size; i++){
                if(max<arr[i])
                max=arr[i];                


             }System.out.println(max);
            }}
       import java.util.Scanner;     
            public class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Size");
        int size=sc.nextInt();
        int arr[]=new int[size];
         System.out.println("Search");
        int search=sc.nextInt();
        int i;
        boolean found=false;
        
        for(i=0; i<size; i++){
            arr[i]=sc.nextInt();
            }
             for(i=0; i<size; i++){
                if(search==arr[i]){
                    found =true;
                break;}
            
            }
                
             if(found){
                System.out.print(i);
             }
             else
             System.out.print("-1");
              }}
            import java.util.Scanner;     
            public class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Size");
        int size=sc.nextInt();
        int arr[]=new int[size];
         System.out.println("Search");
        int key=sc.nextInt();
        int i;
        System.out.println("enter the value");
        
          for(i=0; i<size; i++){
            arr[i]=sc.nextInt();
            }
            int count=0;
             for(i=0; i<size; i++){
                if(key>=arr[i]){
                    count++;}
           }
            System.out.print(count);
}}
        import java.util.*;
        public class array{
            public static void main(String[] args) {
                Scanner sc=new Scanner(System.in);
                System.out.println("Enter the size");
                int size=sc.nextInt();
                int arr[]=new int[size];
                for(int i=0; i<arr.length; i++){
                    arr[i]=sc.nextInt();
                }

                System.out.println(Arrays.toString(arr));
                array ob=new array();
            ob.reverse(arr);

            }
             void reverse(int[] k){
                   int i=0; int j=k.length-1;
                   while (i<j) {
                    int temp=k[i];
                    k[i]=k[j];
                    k[j]=temp;
                    i++;
                    j--;
                    }
                    System.out.println(Arrays.toString(k));
                    
            }
        }*/
        import java.util.*;
        public class array{
            public static void main(String[] args) {
                Scanner sc=new Scanner(System.in);
                System.out.println("Enter the size");
                int size=sc.nextInt();
                int arr[]=new int[size+1];
                System.out.println("elements");
                for(int i=0; i<arr.length; i++){
                    arr[i]=sc.nextInt();
                }
                System.out.println("insertion");
                int I=sc.nextInt();
                System.out.println("position");
                int p= sc.nextInt();
            System.out.println(Arrays.toString(insertion(arr, p, I)));
             }
                static int [] insertion(int[] k,int p,int I){
                    
                       for(int i=k.length-1; i>p-1; i--){
                           k[i+1]=k[i];
                         }
                         k[p-1]=I;
                         return k;
                       }



                }
            