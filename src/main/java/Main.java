import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        System.out.print("$ ");
        String s=sc.nextLine();
        String[] a= s.split(" ");
        if(a[0].equals("echo")){
        for(int i=1;i<a.length;i++){    
            System.out.print(a[i]);
         if(i<a.length-1){
            System.out.print(" ");
         }   
        }
        System.out.println("");
        }
    }
}