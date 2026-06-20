import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        String N=System.getProperty("user.dir");
        while(true){
        System.out.print("$ ");
        String s=sc.nextLine();
        if(s.equals("exit")){
            System.exit(0);
        }
        else if(s.startsWith("echo")){
            System.out.println(s.substring(5));
        }
        else if(s.equals("pwd")){
            System.out.println(N);
        }
        else if(s.startsWith("cd ")){
            String O=s.substring(3);
            File P;
            if (O.equals("~")){
                String Q=System.getenv("HOME");
                P=new File(Q);
            }
            else if(O.startsWith("/")){
                P=new File(O);
            }
            else{
                P=new File(N,O);
            }
            if(P.exists() && P.isDirectory()){
                  N=P.getCanonicalPath();
            }
            else{
                System.out.println("cd: "+O+": No such file or directory");
            }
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
        else if(B.equals("pwd")){
            System.out.println("pwd is a shell builtin");
        }
        else if(B.equals("cd")){
            System.out.println("cd is a shell builtin");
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
            String[] F=s.split(" ");
            String G=F[0];
            String C=System.getenv("PATH");
            String[] D=C.split(File.pathSeparator);
            boolean H=false;
            for(int i=0;i<D.length;i++){
                File E=new File(D[i],G);
                if(E.exists() && E.canExecute()){
                    H=true;
                    ProcessBuilder I=new ProcessBuilder(F);
                    I.redirectErrorStream(true);
                    Process J=I.start();
                    BufferedReader K=new BufferedReader(new InputStreamReader(J.getInputStream()));
                    String L;
                    while((L=K.readLine())!=null){
                        System.out.println(L);
                    }
                    J.waitFor();
                    break;
                }
            }
            if(!H){
            System.out.println(s+": command not found");
            }
        }
        }
    }
}


