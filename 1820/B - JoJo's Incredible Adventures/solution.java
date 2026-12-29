import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            String s=fs.next();
            int n=s.length();
            long max=0;
            int left=0;
            for(int i=0;i<(2*n-1);i++){
                if(s.charAt(i%n) == '0'){
                    left=i+1;
                }
            else{
                max=(long)Math.max(max,(long)(i-left+1));
            }
    }
    if(max>=n){
        out.println(1L*n*n);
        continue;
    }
long ans=max;
for(int i=1;i<n;i++){
    ans=(long)Math.max(ans,1L*i*(max-(i-1)));
}
out.println(ans);
 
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