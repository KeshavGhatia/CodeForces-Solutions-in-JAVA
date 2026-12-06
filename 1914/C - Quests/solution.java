import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            int k=fs.nextInt();
            int[] a=new int[n];
            int[] b=new int[n];
            long ans=0;
            int curr;
            for(int i=0;i<2*n;i++){
                if(i < n) a[i]=fs.nextInt();
                else{
                    curr=fs.nextInt();
                    if((i-n) == 0) b[i-n]=curr;
                    else{
                        b[i-n]=Math.max(b[i-n-1],curr);
                    }
            }
    }
ans=(long)(k-Math.min(k,n))*b[Math.min(k,n)-1];
for(int i=Math.min(k,n)-2;i >= 0;i--){
    ans=(long)Math.max(ans+a[i+1],1L*(k-i-1)*b[i]);
}
out.println(ans+a[0]);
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