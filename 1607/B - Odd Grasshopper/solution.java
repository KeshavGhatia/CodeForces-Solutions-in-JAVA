import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            long x0=fs.nextLong();
            long n=fs.nextLong();
            long ans=0;
            if(n%4 == 0){
                ans =x0;
            }
        else if(n%4 == 1){
            ans = (x0 & 1) == 0 ? x0-n : x0+n;
        }
    else if(n%4 == 2){
        ans=(x0 & 1) == 0 ? x0+1 : x0-1;
    }
else{
    ans=(x0 & 1) == 0 ? x0+n+1: x0-n-1;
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