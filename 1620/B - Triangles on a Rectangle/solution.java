import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            long w=fs.nextLong();
            long h=fs.nextLong();
            long xbase=0,ybase=0,xxbase=0,yybase=0;
            for(int i=0;i<4;i++){
                int k=fs.nextInt();
                long max=0,min=Integer.MAX_VALUE;
                for(int j=0;j<k;j++){
                    long curr=fs.nextLong();
                    max=Math.max(max,curr);
                    min=Math.min(min,curr);
                }
            if(i == 0) xbase=max-min;
            else if(i == 1) yybase=max-min;
            else if(i == 2) ybase=max-min;
            else xxbase=max-min;
        }
    long ans=0;
    ans=(long)Math.max(xbase*h,Math.max(ybase*w,Math.max(xxbase*w,yybase*h)));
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