import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            int q=fs.nextInt();
            int sum=0;
            int[] arr= new int[n];
            for(int i=0;i<n;i++){
                sum += fs.nextInt();
                arr[i]=sum;
            }
        for(int i=0;i<q;i++){
            int l=fs.nextInt();
            int r=fs.nextInt();
            int k=fs.nextInt();
            int leftsum=0;
            if(l != 1) leftsum=arr[l-2];
            int rightsum=arr[n-1]-arr[r-1];
            int totsum=leftsum+rightsum+(r-l+1)*k;
            out.println(totsum%2 == 0 ? "NO" : "YES");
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