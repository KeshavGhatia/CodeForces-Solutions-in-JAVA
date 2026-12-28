import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = 1;
        while (t-- > 0) {
            int n=fs.nextInt();
            String s=fs.next();
            int largest=0,smallest=-1;
            for(int i=1;i<n;i++){
                if(s.charAt(i)<s.charAt(largest)){
                    smallest=i;
                    break;
                }
            else largest=i;
        }
    if(smallest == -1) out.println("NO");
    else{
        out.println("YES");
        out.println((largest+1)+" "+(smallest+1));
    }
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