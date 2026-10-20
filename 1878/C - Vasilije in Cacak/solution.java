import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        // asdkfjhaskjdfhjksadhfjkashdfjkhaskjfdh
 
        int t = 1;
        t = fs.nextInt();
        while (t-- > 0) {
            long n=fs.nextLong();
            long k=fs.nextLong();
            long x=fs.nextLong();
            long lastk=0;
            lastk=(n-k)*k+(k*(k+1)/2);
            if(k*(k+1)/2 <= x && lastk>=x) out.println("YES");
            else out.println("NO");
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