import java.io.*;
import java.util.*;
import java.math.BigInteger;
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            BigInteger c=BigInteger.valueOf(fs.nextLong());
            BigInteger sum=BigInteger.ZERO;
            BigInteger sq_sum=BigInteger.ZERO;
            for(int i=0;i<n;i++){
                BigInteger curr=BigInteger.valueOf(fs.nextLong());
                sum=sum.add(curr);
                sq_sum=sq_sum.add(curr.multiply(curr));
            }
        BigInteger N=BigInteger.valueOf(n);
        BigInteger disc= sum.multiply(sum).subtract(N.multiply(sq_sum.subtract(c)));
        BigInteger ans=disc.sqrt().subtract(sum).divide(BigInteger.TWO.multiply(N));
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