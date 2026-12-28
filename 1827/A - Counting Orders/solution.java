import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        long mod=1_000_000_007;
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            long[] a=new long[n];
            long[] b=new long[n];
            for(int i=0;i<n;i++){
                a[i]=fs.nextLong();
            }
        for(int i=0;i<n;i++){
            b[i]=fs.nextLong();
        }
    Arrays.sort(a);
    Arrays.sort(b);
    int k=0;
    long ans=1;
    for(int i=0;i<n;i++){
        while(k<n && a[i]>b[k]) k++;
        a[i]=k-i;
        ans=(1L*ans*a[i])%mod;
    }
 
out.println((ans <= 0) ? 0 : ans);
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