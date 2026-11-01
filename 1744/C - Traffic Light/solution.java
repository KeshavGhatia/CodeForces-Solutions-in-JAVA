import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            char c=fs.next().charAt(0);
            String s=fs.next();
            s += s;
            int left=0,right=0,max_len=0;
            while(left<n && s.charAt(left) != c) left++;
            while(left<n && right<2*n){
                if(s.charAt(right) == 'g'){
                    max_len=Math.max(max_len,right-left);
                    left=right+1;
                    while(left<n && s.charAt(left) != c) left++;
                }
            right++;
        }
        out.println(max_len);
 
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