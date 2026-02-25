/*import java.util.Scanner;
public class leet {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
     String s1=new String();
         s1=sc.nextLine();
         String s2=new String();
      s2=sc.nextLine();
      leet v=new leet();
    System.out.println(v.anagram(s1,s2));
 }
     boolean anagram(String s1,String s2){
        char[] a1=s1.toCharArray();
        char[] a2=s2.toCharArray();
        int fre[]=new int[26];
         if(a1.length!=a2.length){
            return false;
         } 
         
         for(int k=0; k<a1.length; k++){
          fre[a1[k]-'a']++;
          fre[a2[k]-'a']--;
        }
        for(int f:fre){
            if(f!=0){
                return false;
            }
        }return true;
    }}
    import java.util.Scanner;
public class leet {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
     String s1=new String();
         s1=sc.nextLine();
         String s2=new String();
      s2=sc.nextLine();
      System.out.println(ransome(s1,s2));
    }
    static boolean ransome(String s1,String s2){
        char[] a1=s1.toCharArray();
        char[] a2=s2.toCharArray();
        int[] ram=new int[26];
        int[] mag=new int[26];
        for(int k=0; k<a1.length; k++){
            ram[a1[k]-'a']++;
            }
        for(int n=0; n<a2.length; n++){
             mag[a2[n]-'a']++;     
        }
        for(int m=0; m<ram.length; m++)
        if(ram[m]>mag[m]){
            return false;
        }
      return true;
    }
}*/
import java.util.Scanner;
public class leet{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         String s=new String(sc.nextLine);
         System.out.print(vowelsreverse(s));
    }
    static String vowelsreverse(String s){
        String n=s.toLowerCase();
        int i=0; int j=s.length();
        String k="aeiou";
        while(i<j){
            if((k==n.charAt(i))&&(k==j)){

            }
    }
}

}