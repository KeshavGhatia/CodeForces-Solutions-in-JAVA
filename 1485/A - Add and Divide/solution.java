import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            long a=fs.nextLong();
            long b=fs.nextLong();
            long cnt=0,mincnt=Integer.MAX_VALUE;
            long left=a,right=b;
            for(int i=0;i<32;i++){
                if(b == 1){ cnt=1; right=b+1; }
                else{ cnt=0; right=b; }
                cnt += i;
                right+=i;
                left=a;
                while(left != 0){ left /= right; cnt++; }
                mincnt=Math.min(cnt,mincnt);
            }
        out.println(mincnt);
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