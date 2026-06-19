// import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {
        // Scanner sc=new Scanner(System.in);
        while(true){
        System.out.print("$ ");
        String s=sc.nextLine();
        String[] A=s.split(" ");
        // if(s.equals("exit")){
        //     System.exit(0);
        // }
        if(A[0].equals("echo")){
        for(int i=1;i<A.length;i++){    
        System.out.print(A[1]);
        }
        if(i<A.length-1){
            System.out.print(" ");
        }
        }
        System.out.println();
    }
    }
}


