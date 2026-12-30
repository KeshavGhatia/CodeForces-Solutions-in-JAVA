import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            int cnt=0;
            long sum=0;
            long min=Integer.MAX_VALUE;
            for(int i=0;i<n;i++){
                long curr=fs.nextLong();
                if(curr<0){
                    cnt++;
                    min=Math.min(min,(-curr));
                    sum += (-curr);
                }
            else{
                min=Math.min(min,curr);
                sum += curr;
            }
    }
if(cnt%2 == 0) out.println(sum);
else{
    out.println(sum-2*min);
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