import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n= fs.nextInt();
            long k=fs.nextLong();
            long b=fs.nextLong();
            long s=fs.nextLong();
            long[] arr=new long[n];
            if(s<b*k || s> (b*k+n*(k-1))) {
                out.println(-1);
                continue;
            }
        s -= (b*k);
        arr[n-1]=(b*k);
        for(int i=n-1;i>=0;i--){
                arr[i]+=Math.min(s,k-1);
                s-=(Math.min(s,k-1));
    }
    if(s==0){
        for(long i : arr) out.print(i+" ");
        out.println();
    }
    else out.println(-1);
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