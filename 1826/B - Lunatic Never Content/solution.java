import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            long[] a=new long[n];
            for(int i=0;i<n;i++){
                a[i]=fs.nextInt();
            }
        int left=0,right=n-1;
        long ans=0;
        while(left <= right){
            long diff=Math.abs(a[left++]-a[right--]);
            ans=gcd(ans,diff);
        }
    out.println(ans);
}
 
out.flush();
}
 
public static long gcd(long a,long b){
    return b == 0 ? a : gcd(b,a%b);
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