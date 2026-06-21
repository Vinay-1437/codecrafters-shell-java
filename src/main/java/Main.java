import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String N = System.getProperty("user.dir");
        ArrayList<Integer> KK = new ArrayList<>();
        ArrayList<String> LL = new ArrayList<>();
        ArrayList<Process> UU = new ArrayList<>();

        while (true) {
            int MM = KK.size();
            ArrayList<Integer> VV = new ArrayList<>();
            for (int NN = 0; NN < MM; NN++) {
                int OO = KK.get(NN);
                String PP = LL.get(NN);
                Process WW = UU.get(NN);
                char QQ = ' ';
                if (NN == MM - 1) {
                    QQ = '+';
                } else if (NN == MM - 2) {
                    QQ = '-';
                }
                if (!WW.isAlive()) {
                    String XX = PP.endsWith(" &") ? PP.substring(0, PP.length() - 2) : PP;
                    String RR = String.format("[%d]%c  %-24s%s", OO, QQ, "Done", XX);
                    System.out.println(RR);
                    VV.add(NN);
                }
            }
            for (int YY = VV.size() - 1; YY >= 0; YY--) {
                int ZZ = VV.get(YY);
                KK.remove(ZZ);
                LL.remove(ZZ);
                UU.remove(ZZ);
            }

            System.out.print("$ ");
            if (!sc.hasNextLine()) break;
            String s = sc.nextLine();
            if (s.trim().isEmpty()) {
                continue;
            }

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

            boolean EE = false;
            if (R.get(R.size() - 1).equals("&")) {
                EE = true;
                R.remove(R.size() - 1);
            }

            if (R.isEmpty()) continue;

            boolean isPipe = false;
            int pipeIdx = -1;
            for (int i = 0; i < R.size(); i++) {
                if (R.get(i).equals("|")) {
                    isPipe = true;
                    pipeIdx = i;
                    break;
                }
            }

            if (isPipe) {
                ArrayList<String> leftCmd = new ArrayList<>(R.subList(0, pipeIdx));
                ArrayList<String> rightCmd = new ArrayList<>(R.subList(pipeIdx + 1, R.size()));

                String aaLeft = null, AALeft = null;
                boolean CCLeft = false, DDLeft = false;
                ArrayList<String> bbLeft = new ArrayList<>();
                for (int cc = 0; cc < leftCmd.size(); cc++) {
                    if (leftCmd.get(cc).equals(">") || leftCmd.get(cc).equals("1>")) {
                        if (cc + 1 < leftCmd.size()) {
                            aaLeft = leftCmd.get(cc + 1);
                            CCLeft = false;
                            cc++;
                        }
                    } else if (leftCmd.get(cc).equals(">>") || leftCmd.get(cc).equals("1>>")) {
                        if (cc + 1 < leftCmd.size()) {
                            aaLeft = leftCmd.get(cc + 1);
                            CCLeft = true;
                            cc++;
                        }
                    } else if (leftCmd.get(cc).equals("2>")) {
                        if (cc + 1 < leftCmd.size()) {
                            AALeft = leftCmd.get(cc + 1);
                            DDLeft = false;
                            cc++;
                        }
                    } else if (leftCmd.get(cc).equals("2>>")) {
                        if (cc + 1 < leftCmd.size()) {
                            AALeft = leftCmd.get(cc + 1);
                            DDLeft = true;
                            cc++;
                        }
                    } else {
                        bbLeft.add(leftCmd.get(cc));
                    }
                }

                String aaRight = null, AARight = null;
                boolean CCRight = false, DDRight = false;
                ArrayList<String> bbRight = new ArrayList<>();
                for (int cc = 0; cc < rightCmd.size(); cc++) {
                    if (rightCmd.get(cc).equals(">") || rightCmd.get(cc).equals("1>")) {
                        if (cc + 1 < rightCmd.size()) {
                            aaRight = rightCmd.get(cc + 1);
                            CCRight = false;
                            cc++;
                        }
                    } else if (rightCmd.get(cc).equals(">>") || rightCmd.get(cc).equals("1>>")) {
                        if (cc + 1 < rightCmd.size()) {
                            aaRight = rightCmd.get(cc + 1);
                            CCRight = true;
                            cc++;
                        }
                    } else if (rightCmd.get(cc).equals("2>")) {
                        if (cc + 1 < rightCmd.size()) {
                            AARight = rightCmd.get(cc + 1);
                            DDRight = false;
                            cc++;
                        }
                    } else if (rightCmd.get(cc).equals("2>>")) {
                        if (cc + 1 < rightCmd.size()) {
                            AARight = rightCmd.get(cc + 1);
                            DDRight = true;
                            cc++;
                        }
                    } else {
                        bbRight.add(rightCmd.get(cc));
                    }
                }

                if (bbLeft.isEmpty() || bbRight.isEmpty()) continue;

                String leftBuiltin = bbLeft.get(0);
                boolean leftIsBuiltin = leftBuiltin.equals("echo") || leftBuiltin.equals("pwd") || leftBuiltin.equals("type") || leftBuiltin.equals("jobs") || leftBuiltin.equals("cd") || leftBuiltin.equals("exit");
                
                String rightBuiltin = bbRight.get(0);
                boolean rightIsBuiltin = rightBuiltin.equals("echo") || rightBuiltin.equals("pwd") || rightBuiltin.equals("type") || rightBuiltin.equals("jobs") || rightBuiltin.equals("cd") || rightBuiltin.equals("exit");

                byte[] leftOutBytes = null;
                if (leftIsBuiltin) {
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    PrintStream ps = new PrintStream(baos);
                    if (leftBuiltin.equals("echo")) {
                        for (int W = 1; W < bbLeft.size(); W++) {
                            if (W > 1) ps.print(" ");
                            ps.print(bbLeft.get(W));
                        }
                        ps.println();
                    } else if (leftBuiltin.equals("pwd")) {
                        ps.println(N);
                    } else if (leftBuiltin.equals("type")) {
                        String B = bbLeft.size() > 1 ? bbLeft.get(1) : "";
                        if (B.equals("echo") || B.equals("exit") || B.equals("type") || B.equals("pwd") || B.equals("cd") || B.equals("jobs")) {
                            ps.println(B + " is a shell builtin");
                        } else {
                            String C = System.getenv("PATH");
                            String[] D = C.split(File.pathSeparator);
                            boolean hh = false;
                            for (int i = 0; i < D.length; i++) {
                                File E = new File(D[i], B);
                                if (E.exists() && E.canExecute()) {
                                    ps.println(B + " is " + E.getAbsolutePath());
                                    hh = true;
                                    break;
                        }
                            }
                            if (!hh) ps.println(B + ": not found");
                        }
                    }
                    ps.flush();
                    leftOutBytes = baos.toByteArray();
                }

                if (rightIsBuiltin) {
                    PrintStream outStream = System.out;
                    if (aaRight != null) {
                        File f = new File(aaRight).isAbsolute() ? new File(aaRight) : new File(N, aaRight);
                        if (f.getParentFile() != null) f.getParentFile().mkdirs();
                        outStream = new PrintStream(new FileOutputStream(f, CCRight));
                    }

                    if (rightBuiltin.equals("type")) {
                        String B = bbRight.size() > 1 ? bbRight.get(1) : "";
                        if (B.equals("echo") || B.equals("exit") || B.equals("type") || B.equals("pwd") || B.equals("cd") || B.equals("jobs")) {
                            outStream.println(B + " is a shell builtin");
                        } else {
                            String C = System.getenv("PATH");
                            String[] D = C.split(File.pathSeparator);
                            boolean hh = false;
                            for (int i = 0; i < D.length; i++) {
                                File E = new File(D[i], B);
                                if (E.exists() && E.canExecute()) {
                                    outStream.println(B + " is " + E.getAbsolutePath());
                                    hh = true;
                                    break;
                                }
                            }
                            if (!hh) outStream.println(B + ": not found");
                        }
                    } else if (rightBuiltin.equals("echo")) {
                        for (int W = 1; W < bbRight.size(); W++) {
                            if (W > 1) outStream.print(" ");
                            outStream.print(bbRight.get(W));
                        }
                        outStream.println();
                    } else if (rightBuiltin.equals("pwd")) {
                        outStream.println(N);
                    }
                    
                    if (outStream != System.out) outStream.close();
                    continue;
                }

                ProcessBuilder pbLeft = new ProcessBuilder(bbLeft);
                pbLeft.directory(new File(N));
                if (AALeft != null) {
                    File f = new File(AALeft).isAbsolute() ? new File(AALeft) : new File(N, AALeft);
                    if (f.getParentFile() != null) f.getParentFile().mkdirs();
                    pbLeft.redirectError(DDLeft ? ProcessBuilder.Redirect.appendTo(f) : ProcessBuilder.Redirect.to(f));
                } else {
                    pbLeft.redirectError(ProcessBuilder.Redirect.INHERIT);
                }
                if (!leftIsBuiltin) {
                    pbLeft.redirectOutput(ProcessBuilder.Redirect.PIPE);
                }

                ProcessBuilder pbRight = new ProcessBuilder(bbRight);
                pbRight.directory(new File(N));
                if (AARight != null) {
                    File f = new File(AARight).isAbsolute() ? new File(AARight) : new File(N, AARight);
                    if (f.getParentFile() != null) f.getParentFile().mkdirs();
                    pbRight.redirectError(DDRight ? ProcessBuilder.Redirect.appendTo(f) : ProcessBuilder.Redirect.to(f));
                } else {
                    pbRight.redirectError(ProcessBuilder.Redirect.INHERIT);
                }

                if (aaRight != null) {
                    File f = new File(aaRight).isAbsolute() ? new File(aaRight) : new File(N, aaRight);
                    if (f.getParentFile() != null) f.getParentFile().mkdirs();
                    pbRight.redirectOutput(CCRight ? ProcessBuilder.Redirect.appendTo(f) : ProcessBuilder.Redirect.to(f));
                } else {
                    pbRight.redirectOutput(ProcessBuilder.Redirect.INHERIT);
                }
                pbRight.redirectInput(ProcessBuilder.Redirect.PIPE);

                Process pLeft = leftIsBuiltin ? null : pbLeft.start();
                Process pRight = pbRight.start();

                final byte[] finalLeftBytes = leftOutBytes;
                Thread transferThread = new Thread(() -> {
                    try (InputStream in = leftIsBuiltin ? new ByteArrayInputStream(finalLeftBytes) : pLeft.getInputStream();
                         OutputStream out = pRight.getOutputStream()) {
                        byte[] buffer = new byte[4096];
                        int read;
                        while ((read = in.read(buffer)) != -1) {
                            out.write(buffer, 0, read);
                            out.flush();
                        }
                    } catch (Exception ignored) {
                    }
                });
                transferThread.setDaemon(true);
                transferThread.start();

                if (EE) {
                    int FFF = 1;
                    if (!KK.isEmpty()) {
                        int max = KK.get(0);
                        for (int i = 1; i < KK.size(); i++) {
                            if (KK.get(i) > max) max = KK.get(i);
                        }
                        FFF = max + 1;
                    }
                    System.out.println("[" + FFF + "] " + pRight.pid());
                    String SS = String.join(" ", R) + " &";
                    KK.add(FFF);
                    LL.add(SS);
                    UU.add(pRight);
                } else {
                    pRight.waitFor();
                    if (!leftIsBuiltin) pLeft.waitFor();
                }
                continue;
            }

            String aa = null;
            String AA = null;
            boolean CC = false;
            boolean DD = false;
            ArrayList<String> bb = new ArrayList<>();
            for (int cc = 0; cc < R.size(); cc++) {
                if (R.get(cc).equals(">") || R.get(cc).equals("1>")) {
                    if (cc + 1 < R.size()) {
                        aa = R.get(cc + 1);
                        CC = false;
                        cc++;
                    }
                } else if (R.get(cc).equals(">>") || R.get(cc).equals("1>>")) {
                    if (cc + 1 < R.size()) {
                        aa = R.get(cc + 1);
                        CC = true;
                        cc++;
                    }
                } else if (R.get(cc).equals("2>")) {
                    if (cc + 1 < R.size()) {
                        AA = R.get(cc + 1);
                        DD = false;
                        cc++;
                    }
                } else if (R.get(cc).equals("2>>")) {
                    if (cc + 1 < R.size()) {
                        AA = R.get(cc + 1);
                        DD = true;
                        cc++;
                    }
                } else {
                    bb.add(R.get(cc));
                }
            }

            if (bb.isEmpty()) continue;

            if (AA != null) {
                File BB = new File(AA);
                if (!BB.isAbsolute()) {
                    BB = new File(N, AA);
                }
                if (BB.getParentFile() != null && !BB.getParentFile().exists()) {
                    BB.getParentFile().mkdirs();
                }
                new FileOutputStream(BB, DD).close();
            }

            String gg = bb.get(0);

            if (gg.equals("exit")) {
                System.exit(0);
            } else if (gg.equals("echo")) {
                PrintStream ee = System.out;
                if (aa != null) {
                    File ff = new File(aa);
                    if (!ff.isAbsolute()) ff = new File(N, aa);
                    if (ff.getParentFile() != null && !ff.getParentFile().exists()) ff.getParentFile().mkdirs();
                    ee = new PrintStream(new FileOutputStream(ff, CC));
                }
                for (int W = 1; W < bb.size(); W++) {
                    if (W > 1) ee.print(" ");
                    ee.print(bb.get(W));
                }
                ee.println();
                if (ee != System.out) ee.close();
            } else if (gg.equals("pwd")) {
                PrintStream ee = System.out;
                if (aa != null) {
                    File ff = new File(aa);
                    if (!ff.isAbsolute()) ff = new File(N, aa);
                    if (ff.getParentFile() != null && !ff.getParentFile().exists()) ff.getParentFile().mkdirs();
                    ee = new PrintStream(new FileOutputStream(ff, CC));
                }
                ee.println(N);
                if (ee != System.out) ee.close();
            } else if (gg.equals("cd")) {
                String O = bb.size() > 1 ? bb.get(1) : "~";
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
                    System.out.println("cd: " + O + ": No such file or directory");
                }
            } else if (gg.equals("type")) {
                PrintStream ee = System.out;
                if (aa != null) {
                    File ff = new File(aa);
                    if (!ff.isAbsolute()) ff = new File(N, aa);
                    if (ff.getParentFile() != null && !ff.getParentFile().exists()) ff.getParentFile().mkdirs();
                    ee = new PrintStream(new FileOutputStream(ff, CC));
                }
                String B = bb.size() > 1 ? bb.get(1) : "";
                if (B.equals("echo") || B.equals("exit") || B.equals("type") || B.equals("pwd") || B.equals("cd") || B.equals("jobs")) {
                    ee.println(B + " is a shell builtin");
                } else {
                    String C = System.getenv("PATH");
                    String[] D = C.split(File.pathSeparator);
                    boolean hh = false;
                    for (int i = 0; i < D.length; i++) {
                        File E = new File(D[i], B);
                        if (E.exists() && E.canExecute()) {
                            ee.println(B + " is " + E.getAbsolutePath());
                            hh = true;
                            break;
                        }
                    }
                    if (!hh) {
                        ee.println(B + ": not found");
                    }
                }
                if (ee != System.out) ee.close();
            } else if (gg.equals("jobs")) {
                PrintStream ee = System.out;
                if (aa != null) {
                    File ff = new File(aa);
                    if (!ff.isAbsolute()) ff = new File(N, aa);
                    if (ff.getParentFile() != null && !ff.getParentFile().exists()) ff.getParentFile().mkdirs();
                    ee = new PrintStream(new FileOutputStream(ff, CC));
                }
                int AAA = KK.size();
                ArrayList<Integer> BBB = new ArrayList<>();
                for (int CCC = 0; CCC < AAA; CCC++) {
                    int DDD = KK.get(CCC);
                    String EEE = LL.get(CCC);
                    Process FFF = UU.get(CCC);
                    char GGG = ' ';
                    if (CCC == AAA - 1) {
                        GGG = '+';
                    } else if (CCC == AAA - 2) {
                        GGG = '-';
                    }
                    if (!FFF.isAlive()) {
                        String HHH = EEE.endsWith(" &") ? EEE.substring(0, EEE.length() - 2) : EEE;
                        String III = String.format("[%d]%c  %-24s%s", DDD, GGG, "Done", HHH);
                        ee.println(III);
                        BBB.add(CCC);
                    } else {
                        String III = String.format("[%d]%c  %-24s%s", DDD, GGG, "Running", EEE);
                        ee.println(III);
                    }
                }
                for (int JJJ = BBB.size() - 1; JJJ >= 0; JJJ--) {
                    int KKK = BBB.get(JJJ);
                    KK.remove(KKK);
                    LL.remove(KKK);
                    UU.remove(KKK);
                }
                if (ee != System.out) ee.close();
            } else {
                String C = System.getenv("PATH");
                String[] D = C.split(File.pathSeparator);
                boolean H = false;
                File executionFile = null;

                File directFile = new File(gg);
                if (directFile.isAbsolute() && directFile.exists() && directFile.canExecute()) {
                    H = true;
                    executionFile = directFile;
                } else if (gg.startsWith("./") || gg.startsWith("../")) {
                    File relativeFile = new File(N, gg);
                    if (relativeFile.exists() && relativeFile.canExecute()) {
                        H = true;
                        executionFile = relativeFile;
                    }
                }

                if (!H) {
                    for (int i = 0; i < D.length; i++) {
                        File E = new File(D[i], gg);
                        if (E.exists() && E.canExecute()) {
                            H = true;
                            executionFile = E;
                            break;
                        }
                    }
                }

                if (H && executionFile != null) {
                    ProcessBuilder I = new ProcessBuilder(bb.toArray(new String[0]));
                    I.directory(new File(N));

                    if (AA != null) {
                        File errorFile = new File(AA);
                        if (!errorFile.isAbsolute()) {
                            errorFile = new File(N, AA);
                        }
                        if (DD) {
                            I.redirectError(ProcessBuilder.Redirect.appendTo(errorFile));
                        } else {
                            I.redirectError(errorFile);
                        }
                    } else {
                        I.redirectError(ProcessBuilder.Redirect.INHERIT);
                    }

                    if (aa != null) {
                        File outputFile = new File(aa);
                        if (!outputFile.isAbsolute()) {
                            outputFile = new File(N, aa);
                        }
                        if (CC) {
                            I.redirectOutput(ProcessBuilder.Redirect.appendTo(outputFile));
                        } else {
                            I.redirectOutput(outputFile);
                        }
                    } else {
                        I.redirectOutput(ProcessBuilder.Redirect.INHERIT);
                    }

                    Process J = I.start();

                    if (EE) {
                        int FFF = 1;
                        if (!KK.isEmpty()) {
                            int max = KK.get(0);
                            for (int i = 1; i < KK.size(); i++) {
                                if (KK.get(i) > max) {
                                    max = KK.get(i);
                                }
                            }
                            FFF = max + 1;
                        }
                        System.out.println("[" + FFF + "] " + J.pid());
                        String SS = String.join(" ", bb) + " &";
                        KK.add(FFF);
                        LL.add(SS);
                        UU.add(J);
                    } else {
                        J.waitFor();
                    }
                } else {
                    System.out.println(gg + ": command not found");
                }
            }
        }
    }
}