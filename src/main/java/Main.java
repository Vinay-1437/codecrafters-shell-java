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
        else if(s.equals("type echo")){
            System.out.println("echo is a shell builtin");
        }
        else if(s.equals("type exit")){
            System.out.println("exit is a shell builtin");
        }
        else if(s.equals("type type")){
            System.out.println("type is a shell builtin");
        }
        else if{
            System.out.println(s.substring(5)+": not found");
        }
        else{
            System.out.println(s+": command not found");
        }
        }
    }
}


