import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            int[] arr=new int[n];
            int ans=0;
            for(int i=0;i<n;i++){
                arr[i]=fs.nextInt();
            }
        ans=Math.max(arr[n-1]-arr[0],ans);
        for(int i=1;i<n;i++){
            ans=Math.max(arr[i]-arr[0],ans);
        }
    for(int i=0;i<n-1;i++){
        ans=Math.max(arr[n-1]-arr[i],ans);
    }
for(int i=0;i<n-1;i++){
    ans=Math.max(arr[i]-arr[i+1],ans);
}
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