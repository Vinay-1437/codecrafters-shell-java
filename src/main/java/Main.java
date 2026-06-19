import java.io.File;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        while(true){
        System.out.print("$ ");
        String s=sc.nextLine();
        if(s.equals("exit")){
            System.exit(0);
        }
        else if(s.startsWith("echo")){
            System.out.println(s.substring(5));
        }
        else if(s.startsWith("type ")){
            String B=s.substring(5);
        if(B.equals("echo")){
            System.out.println("echo is a shell builtin");
        }
        else if(B.equals("exit")){
            System.out.println("exit is a shell builtin");
        }
        else if(B.equals("type")){
            System.out.println("type is a shell builtin");
        }
        else{
            String C=System.getenv("PATH");
            String[] D=C.split(File.pathSeparator);
            boolean found = false;
            for(int i=0;i<D.length;i++){
                File E=new File(D[i],B);
                if(E.exists() && E.canExecute()){
                       System.out.println(B+" is "+E.getAbsolutePath());
                       found=true;
                }
            }
            if(!found){
                System.out.println(B+": not found");
            }
        }
        }
        else{
            System.out.println(s+": command not found");
        }
        }
    }
}


