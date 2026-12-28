import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = 1;
        t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            int xor=0;
            for(int i=0;i<n;i++){
                int x=fs.nextInt();
                //xor=xor^x;
            }
        if(n%2 == 0){
            out.println(2);
            out.println(1+" "+n);
            out.println(1+" "+n);
        }
    else{
        out.println(4);
        out.println(1+" "+(n-1));
        out.println(1+" "+(n-1));
        out.println(n-1+" "+n);
        out.println(n-1+" "+n);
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