import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            String n=fs.next();
            int cnt=Integer.MAX_VALUE,len=n.length();
            for(int i=len-1;i >= 0;i--){
                for(int j=len-1;j > i;j--){
                    if((n.charAt(i) == '0' && n.charAt(j) == '0') || (n.charAt(i) == '2' && n.charAt(j) == '5') || (n.charAt(i) == '5' && n.charAt(j) == '0') || (n.charAt(i) == '7' && n.charAt(j) == '5')){
                        cnt=Math.min(cnt,len-2-i);
                    }       
                }
        }
    out.println(cnt);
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