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
}
//right diagonal    
import java.util.Scanner;
public class anagram{
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int r = sc.nextInt();
    int c = sc.nextInt();
    int arr[][]=new int[r][c];
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            arr[i][j]=sc.nextInt();
        }
    }
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){

     System.out.print(arr[i][j]+"");
    }
     System.out.println();
    }
      int y=r;
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            if(j==y-1){
                System.out.print(arr[i][j]);
            }
        
        }y--;
        System.out.println();
    }
 
 }
}
//add two matrix

import java.util.Scanner;
public class anagram{
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int r = sc.nextInt();
    int c = sc.nextInt();
    int arr[][]=new int[r][c];
    int brr[][]=new int[r][c];
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            arr[i][j]=sc.nextInt();
        }
    }
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){

     System.out.print(arr[i][j]+"");
    }
     System.out.println();
    }

for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            brr[i][j]=sc.nextInt();
        }
    }
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){

     System.out.print(brr[i][j]+"");
    }
     System.out.println();
    }
    int sum[][]=new int[r][c];
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            sum[i][j]=arr[i][j]+brr[i][j];
        }
     System.out.println();
    }
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            System.out.print(sum[i][j]+"");
        }
     System.out.println();
    }
    

 }}
import java.util.Scanner;
public class anagram{
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int r = sc.nextInt();
    int c = sc.nextInt();
    int arr[][]=new int[r][c];
    int brr[][]=new int[r][c];
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            arr[i][j]=sc.nextInt();
        }
    }
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){

     System.out.print(arr[i][j]+"");
    }
     System.out.println();
    }

for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            brr[i][j]=sc.nextInt();
        }
    }
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){

     System.out.print(brr[i][j]+"");
    }
     System.out.println();
    }
    int mul[][]=new int[r][c];
    

}}
//diagonal sum
import java.util.Scanner;
public class anagram{
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int r = sc.nextInt();
    int c = sc.nextInt();
    int arr[][]=new int[r][c];

    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            arr[i][j]=sc.nextInt();
        }
    }
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            System.out.print(arr[i][j]+" ");
        }
        System.out.println();
    }
    int sum=0;
    for(int i=0; i<r; i++){
        sum=sum+arr[i][i];}
        System.out.println(sum);

}}
//Symmetic matrix
import java.util.Scanner;
public class anagram{
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int r = sc.nextInt();
    int c = sc.nextInt();
    int arr[][]=new int[r][c];

    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            arr[i][j]=sc.nextInt();
        }
    }
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            System.out.print(arr[i][j]);
        }System.out.println();
    }
    int res [][]=new int[r][c];
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
           res[i][j]=arr[j][i]; 
         }
        System.out.println();
    }
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            System.out.print(res[i][j]);

}System.out.println();

}
boolean symmetric=true;
       for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            if(res[i][j]!=arr[i][j]){
               symmetric = false;
                       }
          
            }
        }
        if(symmetric){
            System.out.println("symmmetric");
        }
        else{
            System.out.println("not");
        }
    }
 }
import java.util.Scanner;
public class anagram{
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int r = sc.nextInt();
    int c = sc.nextInt();
    int arr[][]=new int[r][c];

    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            arr[i][j]=sc.nextInt();
        }
    }
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            System.out.print(arr[i][j]);
        }System.out.println();
    }
    boolean found=true;
    for(int i=0; i<r; i++){
           if(arr[i][i]!=1){
                found=false;
            
        }}
        if(found){
            System.out.print("Identity matrix");
        }
        else{
            System.out.print(" not Identity matrix");
        }

}}
import java.util.Scanner;
public  class anagram{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int candles[]=new int[n];
        for(int i=0; i<n; i++){
            candles[i]=sc.nextInt();
        }
      int  max=candles[0];
      int count=0;
      for(int j=1; j<candles.length; j++){
        if(max<candles[j]){
             max=candles[j];   
        }
       }
        for(int j=0; j<candles.length; j++){
            if(candles[j]==max){
                count++;
            }
        }System.out.println(count);
      
  
    }
}

public  class anagram{
    public static void main(String args[]){
        
        
        int rank[]={100,100,50,40,20,10};
        int player[]={5,25,50,120};
        int j=0;
        int i=0;
        for( i=0; i<rank.length; i++){
        while(j<player.length){
           if(rank[i]>=100){
            if(player[j]>=100){
             System.out.println("1");
           }}
           else if(rank[i]>=50&&rank[i]<=100){
            if(player[j]>=50&&player[j]<=100){
            System.out.println("2");
           }}
          else if(rank[i]>=40&&rank[i]<=50){
            if(player[j]>=40&&player[j]<=50){
                System.out.println("3");
           }}
           else if(rank[i]>=20&&rank[i]<=40){
             if(player[j]>=20&&player[j]<=40){
                System.out.println("4");
           }}
           else if(rank[i]>=10&&rank[i]<=20){
             if(player[j]>=10&&player[j]<=20){
                System.out.println("5");
           }}
           else{
                 System.out.println("6");
           }
          j++;
           
}

}
}}

public  class anagram{
    public static void main(String args[]){
        int a[]={5,6,7};
        int b[]={3,6,10};
        int alice=0;
        int bob=0;
        for(int i=0; i<a.length;i++){
            if(a[i]==b[i]){
               continue;
            }
            else if(a[i]<b[i]){
                bob++;
            }
            else{
                alice++;
            }
        }
        System.out.println("{"+alice+","+bob+"}");

    }}*/
   
public  class anagram{
    public static void main(String args[]){
        String s[]={"have a nice day"};
        for(int i=0; i<s.length; i++){
            if(s[i]==" "){
                s[]=s[i];
            }
        }
        for(String s1:s){
            System.out.print(s1);
        }
    

    }}