/*import java.util.Scanner;
public class week1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int c;
        int a=sc.nextInt();
        int b=sc.nextInt();
        c=a+b;
        System.out.print(c);
     }
    }
   ***********************************************************************************  
import java.util.Scanner;
public class week1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int i;
        for( i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        for(int a:arr){
            System.out.println(a);
        }
        for(i=0; i<n; i++){
        if(arr[i]%2==0){
            System.out.println("even ");
        }
        else
        System.out.println("odd");}
    }}********************************************************************************************
        import java.util.Scanner;
public class week1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int i;
        for( i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        for(int a:arr){
            System.out.println(a);}

            for(i=0; i<n; i++){
                if(arr[i]>0){
                    System.out.println("positive");
                }
                else if(arr[i]<0){
                    System.out.println("negative");
                }
                else
                System.out.println("0 is nuclear");

            }
        }
    }
    *************************************************************************************
import java.util.Scanner;
public class week1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int i;
        for( i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        for(int a:arr){
            System.out.println(a);}

            for(i=0; i<n; i++){
                if(arr[i]%3==0&&arr[i]%5==0){
                    System.out.println("fizzbuzz");
                }
                else if(arr[i]%3==0){
                    System.out.println("fizz");
                }
                else if(arr[i]%5==0){
                    System.out.println("buzz");
                }
                else
                System.out.println(arr[i]);
            }
        }
    }*************************************************************************
    import java.util.Scanner;
public class week1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        System.out.println("enter");
        for(int i=0; i<n; i++){
            a[i]=sc.nextInt();}
            
        System.out.println("number");
        for(int i:a){
            System.out.println(i);

        }
        for(int i=0; i<n; i++){
            
        }
        }}*********************************************************************
        import java.util.Scanner;
public class week1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int days=sc.nextInt();
    int temp=days;
    
        while(days>365){
            days=days/365;

       }System.out.println( "year:" +days);
       int n=temp%365;
       if(n>30){
        System.out.println("month"+n/30);
        System.out.println("days" +n%30);
        
       }
       }}**********************************************************************************************
      import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            int a=sc.nextInt();
            int b=sc.nextInt();
            
            if(a>b){
                System.out.println("max"+a);
                System.out.println("min"+b);
            }
            else{
                System.out.println("min"+a);
                System.out.println("max"+b);}
             }}******************************************************************************************
       import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            int size=sc.nextInt();

            int a[]=new int[size];
            int i;
            int max=0;
            for( i=0; i<size; i++){
                a[i]=sc.nextInt();
            }
            System.out.println("values");
            for(int k:a){
                System.out.println(k);

            }
            System.out.println("max");
            
            for(i=0; i<size; i++){
                if(a[i]>max){
                    max=a[i];}
    
            }System.out.println(max);

        }}*****************************************************************************************
        
 import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            if(n>0){
                System.out.println("Positive");
            }
            else if(n<0){
                System.out.println("Negative");
            }
            else
            System.out.println("it is zero");
        }
    }***********************************************************************************************
            
 import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
             System.out.println("Age");
            int age=sc.nextInt();
             System.out.println("code");
            int code=sc.nextInt();
            
            if(age<25&&code==1){
                System.out.println("Group 1");
            }
            else if(age<25&&code==2){
            System.out.println("Group 2");
            }
            else if(age>=25&&age<=45&&code==1){
                System.out.println("Group 3");
            }
            else if(age>=25&&age<=45&&code==2){
                System.out.println("Group 4"); }
                else if(age>45){
                    System.out.println("Group 5");
                }
                else 
                 System.out.println("Invalid");

            } }*****************************************************************************
            import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
             System.out.println("Age");
            int age=sc.nextInt();
             System.out.println("Addcard");
            int addcard=sc.nextInt();
            System.out.println("Employee");
            int Employee=sc.nextInt();
            System.out.println("income");
            int income=sc.nextInt();
            if((age>21||age<60)&&(addcard>18)&&(income>300000)){
              
             switch(Employee){
                case 1:
                System.out.println("Salaried");
                break;
                case 2:
                System.out.println("SelfEmployee");
                break;
                case 3:
                System.out.println("Student ");
                break;
                case 4:
                System.out.println("retired Pensioner");
                break;
                }
                 System.out.println("eligible");
                
                } 
        
                else{
                    System.out.println("not");
                }
            
        }}

/*import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
             System.out.println("number");
            int a=sc.nextInt();
            int b= sc.nextInt();
            int c=sc.nextInt();
            if(a==b&&b==c){
           System.out.println("equilatera triangle");
            }
            else if((a!=b&&b==c)||(a==b&&b!=c)){
                System.out.println("Isocles triangle");
            }
            else {
            if(a!=b&&b!=c){
                  System.out.println("scalanea triangle");
            }
        }
        }}***************************************************************************
        import java.util.Scanner; 
        import java.util.Arrays;
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
             int a=sc.nextInt();
            int n[]=new int[a];
            int i;
            for(i=0; i<a; i++){
                n[i]=sc.nextInt();
            }
            System.out.println("the numbers");
            for(i=0; i<a; i++){
               
            }System.out.println("Sorted elements");
           Arrays.sort(n);
        for(i=a-1; i>=0; i--){
        System.out.println(n[i]);
        }

}}
 import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
             int a=sc.nextInt();
         for(int i=1; i<=10; i++){
                if(i%2==0){
                    System.out.println(i);
                }
            }
        }}***************************************************************
        import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
             int a=sc.nextInt();
             int sum=0;
         for(int i=1; i<=a; i++){
                if(i%2==0){
                    sum=sum+i;
                }
            }System.out.print(sum);
        }}******************************************************************************
         import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
             int a=sc.nextInt();
             int even=0;
             int odd=0;
             for(int i=0; i<=a; i++){
                if(i%2==0){
                  even=even+i;
                }
                else{
                       odd=odd+i; }
                    }
        System.out.println(even);
             System.out.print(odd);
            }
    }*************************************************************************************
    import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
           //int n=sc.nextInt();
            int fact=sc.nextInt();
                if(fact<0){
                    System.out.println("not factorial");}

                 else{
                     int factorial=1;
                     for(int i=1; i<=fact; i++){
                    factorial=factorial*i;
                }System.out.println(factorial);
               }}}*********************************************************************************
              import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
           int n=sc.nextInt();
           int a[]=new int[n];
           for(int i=0; i<n; i++){
            a[i]=sc.nextInt();
           }System.out.println("reverse");  
           for(int j=n-1; j>=0; j--){
              System.out.println(a[j]);
           }
        }}*************************************************************************************************
         import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
           int n=sc.nextInt();
           int sum=0;
           for(int i=1; i<=n; i++){
            if(i%3==0||i%5==0){
            sum=sum+i;
            }
           }   System.out.println(sum); 
           
        }}************************************************************************************
         import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
           int n=sc.nextInt();
           int a[]=new int[n];
           for(int i=1; i<n; i++){
              a[i]=sc.nextInt();
           }
           int count=0;
           for(int j=0; j<n; j++) {
            count++;
           } System.out.println(count);
        }}**************************************************************************************

import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
           char  ch=sc.next().charAt(0);
           if(Character.isDigit(ch)){
            System.out.println("it is digit");
           }
          else if(Character.isAlphabetic(ch)){
            System.out.println("it is alphabetic");
          }
          else {
            System.out.println("special charcter");
          }

        }}********************************************************************
        import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
            int n=sc.nextInt();
            int temp=n;
            int sum=0;
            while(n>0){
                int digit=n%10;
                sum=sum+digit;
                n=n/10;
             }
             System.out.println(sum);
             if(temp%sum==0){
                System.out.println("harshed number");
             }
             else
             System.out.println("not Harshed number");
            }}*********************************************************************************
            import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
            int n=sc.nextInt();
            int sum=0; 
            for(int i=1; i<n; i++){
                 if(n%i==0){
                    sum=sum+i;
                  }

        }System.out.println(sum);
        if(sum==n){
System.out.println("perfect");
        }
        else{
System.out.println("not");
        }
    }}***********************************************************************************
    import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
            int n=sc.nextInt();
            int i=1;
            int count=0;
            while(i<=n){
                if(n%i==0){
                  count++;
                }i++;
                }System.out.println(count);
                if(count==2){
                    System.out.println("prime");
                }
                else
                System.out.print("not prime");
            
        
        }
    }**************************************************************************************
import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
            int n=sc.nextInt();
            if(n<0){
                System.out.println("not valid");
            }
            else{
           int temp=0;
            for(int a=0; a<n; a++){
        
                temp=a*a;
              }  System.out.println(temp);
            }

        }}*************************************************************************************
        
import java.util.Scanner;

public class week1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input in one line separated by space
        double start = sc.nextDouble();
        double end = sc.nextDouble();

        // Calculate distance traveled
        double distance = end - start;

        // Calculate remuneration at Rs. 25 per mile
        double remuneration = distance * 25;

        // Display output with exactly 2 decimal places
        System.out.printf("%.2f %.2f", distance, remuneration);
    }
}***************************************************************************************
import java.util.Scanner; 
      public class week1{
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.println("number");
            int n=sc.nextInt();
            int digit;
            int arm;
            int sum=0;
            int temp=n;
            while(n>0){
                digit=n%10;
                 arm=digit*digit*digit;
                  sum=sum+arm;
                n=n/10;
            }
            System.out.println(sum);
            if(sum==temp){
                System.out.println("Armstrong number");
            }
            else{
                System.out.println("not");
            }
        }}*******************************************************************************/