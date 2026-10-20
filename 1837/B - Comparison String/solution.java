import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            String s=fs.next();
            int curr=-1;
            int cnt=1,max=1;
            for(int i=0;i<n;i++){
                if((s.charAt(i) == '<' && curr==0) || (s.charAt(i) == '>' && curr==1)){
                    cnt++;
                    max=Math.max(max,cnt);
                }
            else{
                cnt=1;
                if(s.charAt(i)=='<') curr=0;
                else curr=1;
            }
    }
    out.println(max+1);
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