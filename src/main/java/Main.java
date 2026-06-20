import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String N = System.getProperty("user.dir");

        while (true) {
            System.out.print("$ ");
            if (!sc.hasNextLine()) break;
            String s = sc.nextLine();
            if (s.trim().isEmpty()) continue;

            ArrayList<String> R = new ArrayList<>();
            StringBuilder S = new StringBuilder();
            boolean T = false;
            boolean X = false;

            for (int U = 0; U < s.length(); U++) {
                char V = s.charAt(U);
                if (V == '\\' && !T && !X) {
                    if (U + 1 < s.length()) {
                        S.append(s.charAt(U + 1));
                        U++;
                    }
                } else if (V == '\\' && X) {
                    if (U + 1 < s.length()) {
                        char Z = s.charAt(U + 1);
                        if (Z == '\\' || Z == '"') {
                            S.append(Z);
                            U++;
                        } else {
                            S.append(V);
                        }
                    } else {
                        S.append(V);
                    }
                } else if (V == '\'' && !X) {
                    T = !T;
                } else if (V == '"' && !T) {
                    X = !X;
                } else if (Character.isWhitespace(V) && !T && !X) {
                    if (S.length() > 0) {
                        R.add(S.toString());
                        S.setLength(0);
                    }
                } else {
                    S.append(V);
                }
            }
            if (S.length() > 0) {
                R.add(S.toString());
            }

            if (R.isEmpty()) continue;

            String AA = null;
            ArrayList<String> BB = new ArrayList<>();
            for (int CC = 0; CC < R.size(); CC++) {
                if (R.get(CC).equals(">") || R.get(CC).equals("1>")) {
                    if (CC + 1 < R.size()) {
                        AA = R.get(CC + 1);
                    }
                    break;
                }
                BB.add(R.get(CC));
            }

            PrintStream originalOut = System.out;
            PrintStream out = System.out;
            if (AA != null) {
                File outputFile = new File(AA);
                if (outputFile.getParentFile() != null && !outputFile.getParentFile().exists()) {
                    outputFile.getParentFile().mkdirs();
                }
                out = new PrintStream(new FileOutputStream(outputFile));
            }

            String cmd = BB.get(0);

            if (cmd.equals("exit")) {
                if (out != originalOut) out.close();
                System.exit(0);
            } else if (cmd.equals("echo")) {
                for (int W = 1; W < BB.size(); W++) {
                    if (W > 1) {
                        out.print(" ");
                    }
                    out.print(BB.get(W));
                }
                out.println();
            } else if (cmd.equals("pwd")) {
                out.println(N);
            } else if (cmd.equals("cd")) {
                String O = BB.size() > 1 ? BB.get(1) : "~";
                File P;
                if (O.equals("~")) {
                    String Q = System.getenv("HOME");
                    P = new File(Q);
                } else if (O.startsWith("/")) {
                    P = new File(O);
                } else {
                    P = new File(N, O);
                }
                if (P.exists() && P.isDirectory()) {
                    N = P.getCanonicalPath();
                } else {
                    System.err.println("cd: " + O + ": No such file or directory");
                }
            } else if (cmd.equals("type")) {
                String B = BB.size() > 1 ? BB.get(1) : "";
                if (B.equals("echo") || B.equals("exit") || B.equals("type") || B.equals("pwd") || B.equals("cd")) {
                    out.println(B + " is a shell builtin");
                } else {
                    String C = System.getenv("PATH");
                    String[] D = C.split(File.pathSeparator);
                    boolean found = false;
                    for (int i = 0; i < D.length; i++) {
                        File E = new File(D[i], B);
                        if (E.exists() && E.canExecute()) {
                            out.println(B + " is " + E.getAbsolutePath());
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        out.println(B + ": not found");
                    }
                }
            } else {
                String C = System.getenv("PATH");
                String[] D = C.split(File.pathSeparator);
                boolean H = false;
                for (int i = 0; i < D.length; i++) {
                    File E = new File(D[i], cmd);
                    if (E.exists() && E.canExecute()) {
                        H = true;
                        ProcessBuilder I = new ProcessBuilder(BB.toArray(new String[0]));
                        I.directory(new File(N));
                        I.redirectError(ProcessBuilder.Redirect.INHERIT);
                        
                        if (AA != null) {
                            I.redirectOutput(new File(AA));
                        }
                        
                        Process J = I.start();
                        
                        if (AA == null) {
                            BufferedReader K = new BufferedReader(new InputStreamReader(J.getInputStream()));
                            String L;
                            while ((L = K.readLine()) != null) {
                                out.println(L);
                            }
                        }
                        J.waitFor();
                        break;
                    }
                }
                if (!H) {
                    System.out.println(cmd + ": command not found");
                }
            }

            if (out != originalOut) {
                out.close();
            }
        }
    }
}