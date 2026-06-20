import java.io.File;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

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

                ArrayList<String> R=new ArrayList<>();

                StringBuilder S=new StringBuilder();

                boolean T=false;
                boolean X=false;

                for(int U=0;U<s.length();U++){

                    char V=s.charAt(U);

                    if(V=='\\' && !T && !X){

                        if(U+1<s.length()){

                            char Y=s.charAt(U+1);

                            S.append(Y);

                            U++;
                        }
                    }
                    else if(V=='\\' && X){

                        if(U+1<s.length()){

                            char Z=s.charAt(U+1);

                            if(Z=='\\' || Z=='"'){
                                S.append(Z);
                                U++;
                            }
                            else{
                                S.append(V);
                            }
                        }
                        else{
                            S.append(V);
                        }
                    }
                    else if(V=='\'' && !X){
                        T=!T;
                    }
                    else if(V=='"' && !T){
                        X=!X;
                    }
                    else if(Character.isWhitespace(V) && !T && !X){

                        if(S.length()>0){
                            R.add(S.toString());
                            S.setLength(0);
                        }
                    }
                    else{
                        S.append(V);
                    }
                }

                if(S.length()>0){
                    R.add(S.toString());
                }

                for(int W=1;W<R.size();W++){

                    if(W>1){
                        System.out.print(" ");
                    }

                    System.out.print(R.get(W));
                }

                System.out.println();
            }

            else if(s.equals("pwd")){
                System.out.println(N);
            }

            else if(s.startsWith("cd ")){

                String O=s.substring(3);

                File P;

                if(O.equals("~")){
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
                            break;
                        }
                    }

                    if(!found){
                        System.out.println(B+": not found");
                    }
                }
            }

            else{

                ArrayList<String> R=new ArrayList<>();

                StringBuilder S=new StringBuilder();

                boolean T=false;
                boolean X=false;

                for(int U=0;U<s.length();U++){

                    char V=s.charAt(U);

                    if(V=='\\' && !T && !X){

                        if(U+1<s.length()){

                            char Y=s.charAt(U+1);

                            S.append(Y);

                            U++;
                        }
                    }
                    else if(V=='\\' && X){

                        if(U+1<s.length()){

                            char Z=s.charAt(U+1);

                            if(Z=='\\' || Z=='"'){
                                S.append(Z);
                                U++;
                            }
                            else{
                                S.append(V);
                            }
                        }
                        else{
                            S.append(V);
                        }
                    }
                    else if(V=='\'' && !X){
                        T=!T;
                    }
                    else if(V=='"' && !T){
                        X=!X;
                    }
                    else if(Character.isWhitespace(V) && !T && !X){

                        if(S.length()>0){
                            R.add(S.toString());
                            S.setLength(0);
                        }
                    }
                    else{
                        S.append(V);
                    }
                }

                if(S.length()>0){
                    R.add(S.toString());
                }

                String[] F=R.toArray(new String[0]);

                String G=F[0];

                String C=System.getenv("PATH");
                String[] D=C.split(File.pathSeparator);

                boolean H=false;

                for(int i=0;i<D.length;i++){

                    File E=new File(D[i],G);

                    if(E.exists() && E.canExecute()){

                        H=true;

                        ProcessBuilder I=new ProcessBuilder(F);

                        I.directory(new File(N));

                        I.redirectErrorStream(true);

                        Process J=I.start();

                        BufferedReader K=new BufferedReader(
                                new InputStreamReader(J.getInputStream()));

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