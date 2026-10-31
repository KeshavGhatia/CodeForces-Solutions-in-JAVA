import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            long n=fs.nextLong();
            int cnt2=0;
            int cnt3=0;
            while(n != 1){
                if(n%2 == 0){
                    n /= 2;
                    cnt2++;
                }
            else if(n%3 == 0){
                n /= 3;
                cnt3++;
            }
            else break;
    }
if(n != 1 || cnt3<cnt2) out.println(-1);
else out.println(cnt2+2*(cnt3-cnt2));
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