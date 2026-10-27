import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int test = fs.nextInt();
        while (test-- > 0) {
            String s=fs.next();
            String t=fs.next();
            StringBuilder st=new StringBuilder();
            int[] hashs=new int[26];
            int[] hasht=new int[26];
            for(int i=0;i<s.length();i++){
                hashs[s.charAt(i)-'A']++;
            }
        for(int i=0;i<t.length();i++){
            hasht[t.charAt(i)-'A']++;
        }
    boolean flag=true;
    for(int i=0;i<s.length();i++){
        int curr=s.charAt(i)-'A';
        if(hashs[curr]>hasht[curr]) hashs[curr]--;
        else if(hashs[curr] == hasht[curr]) st.append(s.charAt(i));
    }
String x=st.toString();
if(x.length() != t.length()){
    out.println("NO");
    continue;
}
else{
    for(int i=0;i<x.length();i++){
        if(t.charAt(i) != x.charAt(i)) flag=false;
    }
}
if(flag) out.println("YES");
else out.println("NO");
 
}
 
out.flush();
}
 
static class FastScanner {
    private final BufferedReader br;
    private StringTokenizer st;
 
    FastScanner(InputStream in) {
        br = new BufferedReader(new InputStreamReader(in));
    }
 
String next() throws IOException {
    while (st == null || !st.hasMoreTokens()) {
        String line = br.readLine();
        if (line == null) return null;
        st = new StringTokenizer(line);
    }
return st.nextToken();
}
 
int nextInt() throws IOException {
    return Integer.parseInt(next());
}
 
long nextLong() throws IOException {
    return Long.parseLong(next());
}
}
}