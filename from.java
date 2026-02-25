

/*public class stringProgram {
    public static void main(String[] args) {
        StringBuilder name=new StringBuilder("HEMA");
        StringBuilder name1=new StringBuilder("HEMA");
        System.out.println(name.hashCode());
        System.out.print(name1.hashCode());}}*/
    
/*public class from{
    public static void main(String[] args) {
        String s1="hema";
        char[] name={'V','S','B'};
        System.out.println(s1.length());
        System.out.println(name.length);
    }
}*/

/*public class from{
    public static void main(String[] args) {
        StringBuilder s1=new StringBuilder("programming");
        System.out.println(s1.delete(4,7));
    }}*/
    /*import java.util.Scanner;
    public class from{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int row=sc.nextInt();
            int col=sc.nextInt();

            int arr[][]=new int[row][col];
            for(int i=0; i<row; i++){
                for(int j=0; j<col; j++){
                    arr[i][j]=sc.nextInt();
                }
            }
            for(int i=0; i<row; i++){
                for(int j=0; j<col; j++){
                    System.out.print(arr[i][j]);
                }System.out.println();
            }
        }
    }*/
    /*import java.util.Scanner;
    public class from{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int row=sc.nextInt();
            int col=sc.nextInt();

            int arr[][]=new int[row][col];
            for(int i=0; i<row; i++){
                for(int j=0; j<col; j++){
                    arr[i][j]=sc.nextInt();
                }
            }
               System.out.print(totalSum(arr));
        }
         
         static int totalSum(int a[][]){
            int row =a.length;
            int col=a[0].length;
            int sum=0;
            for(int i=0; i<row; i++){
                for(int j=0; j<col; j++){
                   sum=sum+a[i][j];
                }
            } return sum;
         }
    }*/

    /*import java.util.Scanner;
    public class from{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int row=sc.nextInt();
            int col=sc.nextInt();

            int arr[][]=new int[row][col];
            for(int i=0; i<row; i++){
                for(int j=0; j<col; j++){
                    arr[i][j]=sc.nextInt();
                }
            }
            System.out.print(rowsum(arr));
            }
            static int rowsum(int a[][]){
                int row=a.length;
                int col=a[0].length;
                int sum=0;
                for(int i=0; i<row; i++){
                     sum=0;
                    for(int j=0; j<col; j++){
                        sum=sum+a[i][j];
                    }
                    System.out.println(sum);
                 } 
                 return  0;
     } 
}*/
import java.util.Scanner;
    public class from{
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int row=sc.nextInt();
            int col=sc.nextInt();

            int arr[][]=new int[row][col];
            for(int i=0; i<row; i++){
                for(int j=0; j<col; j++){
                    arr[i][j]=sc.nextInt();
                }
            }
            colsum(arr);
        }
        static void colsum(int a[][]){
            int row=a.length;
            int col=a[0].length;
            for(int i=0; i<col; i++){
                int sum=0;
                for(int j=0; j<row; j++){
                    sum=sum+a[j][i];
                }
                System.out.println(sum);
            }
        }
        }
          

