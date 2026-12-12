import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            int k=fs.nextInt();
            int a=fs.nextInt();
            int b=fs.nextInt();
            long[] x=new long[n];
            long[] y=new long[n];
            for(int i=0;i<n;i++){
                x[i]=fs.nextLong();
                y[i]=fs.nextLong();
            }
        long dist_ab=Math.abs(x[a-1]-x[b-1])+Math.abs(y[a-1]-y[b-1]);
        long min_a= a <= k ? 0 : Long.MAX_VALUE/2;
        long min_b= b <= k ? 0 : Long.MAX_VALUE/2;
        for(int i=0;i<k;i++){
            min_a=Math.min(Math.abs(x[a-1]-x[i])+Math.abs(y[a-1]-y[i]),min_a);
            min_b=Math.min(Math.abs(x[b-1]-x[i])+Math.abs(y[b-1]-y[i]),min_b);
        }
    out.println(Math.min(dist_ab,min_a+min_b));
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