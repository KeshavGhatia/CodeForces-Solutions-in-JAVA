import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int cnt=0;
            long a=fs.nextLong();
            long b=fs.nextLong();
            while(a != b){
                if(b>a){
                    if(a*2>b) break;
                    for(int i=3;i >= 1;i--){
                        if(a*(1L << i) <= b){ a *= (1L << i); break; }
                    }
            }
        else{
            if(a%2 != 0 || a/2<b) break;
            for(int i=3;i >= 1;i--){
                if((a%(1L << i)) == 0 && (a/(1L << i)) >= b){ a /= (1L << i); break;}
            }
 
    }
cnt++;
}
if(a == b) out.println(cnt);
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