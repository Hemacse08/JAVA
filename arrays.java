/*import java.util.Scanner;
public class arrays{
    public static void main(String[] args) {
        int a[]=new int[10];
        Scanner sc =new Scanner(System.in);
    for(int i=0; i<10; i++){
        a[i]=sc.nextInt();
    }
    for(int j=0; j<a.length; j++){
          if(a[j]%2==0){
            System.out.println(a[j]);
          }
    }
    }
    }
import java.util.Scanner;
public class arrays{
    public static void main(String[] args) {
         Scanner sc =new Scanner(System.in);
         int size=sc.nextInt();
        int a[]=new int[10];
    
        int sum =0;
    for(int i=0; i<size; i++){
        a[i]=sc.nextInt();
        sum=sum+a[i];
    }
    System.out.println("The sum of array elements is: " + sum);
       int average=sum/size;
       System.out.println("The average of array elements is: " + average);
    }
    }   
   import java.util.Scanner;
public class arrays{
    public static void main(String[] args) {
         Scanner sc =new Scanner(System.in);
         int size=sc.nextInt();
        int a[]=new int[size];
    
        
    for(int i=0; i<size; i++){
        a[i]=sc.nextInt();
    }
    int min=Integer.MAX_VALUE;
    int max=Integer.MIN_VALUE;
    for(int j=0;j<size;j++){
        if(a[j]<min){
            min=a[j];
        }
    } System.out.println(min);
    for(int k=0;k<size;k++){
        if(a[k]>max){
           max=a[k]; 
        }
    }
    System.out.println(max);

}}
import java.util.Scanner;
public class arrays{
    public static void main(String[] args) {
         Scanner sc =new Scanner(System.in);
         int size=sc.nextInt();
        int a[]=new int[size];
    
        
        int oddcount =0;
        int evencount=0;
    for(int i=0; i<size; i++){
        a[i]=sc.nextInt();
    }
        for(int j=0; j<a.length; j++){
            if(a[j]%2==0){
                evencount++;
            }
            else{
                oddcount++;
            }

        }
        System.out.println(evencount);
        System.out.print(oddcount);
    }}
 import java.util.Scanner;
public class arrays{
    public static void main(String[] args) {
         Scanner sc =new Scanner(System.in);
         int size=sc.nextInt();
        int a[]=new int[size];
        for(int i=0; i<size; i++){
            a[i]=sc.nextInt();
        }
        for(int j=0; j<a.length; j++){
            if(a[j]%2==0){
                System.out.print(j+" ");
            }
        }

    }}
    import java.util.Scanner;
public class arrays{
    public static void main(String[] args) {
         Scanner sc =new Scanner(System.in);
         int size=sc.nextInt();
         int rep=sc.nextInt();
        int a[]=new int[size];
        int count=0;
        for(int i=0; i<size; i++){
            a[i]=sc.nextInt();
        }
        for(int j=0; j<a.length; j++){
            if(a[j]==rep){
                count++;
            }
        }
    System.out.println(count);
    }}
   import java.util.Scanner;
public class arrays{
    public static void main(String[] args) {
         Scanner sc =new Scanner(System.in);
         int size=sc.nextInt();
         int a[]=new int[size];
         for(int i=0; i<a.length; i++){
            
         }

    }}
   import java.util.Scanner;

public class arrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String s = sc.nextLine().toLowerCase();

        int[] count = new int[26]; 

        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                count[ch - 'a']++;
            }
        }

        
        for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                System.out.print((char)(i + 'a') + "=" + count[i] + ",");
            }
        }
    }
}
public class arrays {
    public static void main(String[] args) {

        String input = "java";
        char[] arr = input.toCharArray();

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == '\0') {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    arr[j] = '\0'; // mark duplicate as null
                }
            }

            System.out.print(arr[i] +"="+ "" + count);

            if (i < arr.length - 1) {
                System.out.print(",");
            }
        }
    }
}
//binary search
import java.util.Scanner;
import java.util.Arrays;
public class arrays{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a[]=new int[5];
        for(int i=0; i<a.length; i++){
            a[i]=sc.nextInt();
        }
        Arrays.sort(a);
        int key=sc.nextInt();
        int low=0; int high=a.length-1;
       int index=-1;
       int mid=0;
       while(low<=high){
        mid=(low+high)/2;
           if(a[mid]==key){
            index=mid;
            System.out.print("the elemen is found"+index);
            break;
            }
            else if(a[mid]<key){
                high=mid-1;
            }
            else{
                low=mid+1;
            }}
            if(index!=-1){
                System.out.println("Element is found"+index);
            }
            else{
                System.out.println("element is not  found");
            }
       
    }
}*/
