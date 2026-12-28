import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            long sum=0;
            int even=-1;
            long max=Long.MIN_VALUE;
            for(int i=0;i<n;i++){
                long curr=fs.nextLong();
                if((even == 1 && curr%2 == 0) || (even == 0 && curr%2 != 0) || sum<0){
                    sum=curr;
                    even = (curr%2 == 0)? 1 : 0;
                }
            else{
                sum += curr;
                even=(curr%2 == 0)? 1 : 0;
            }
            max=Math.max(max,sum);
    }
    out.println(max);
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