import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            long[] arr=new long[n];
            for(int i=0;i<n;i++){
                long curr=fs.nextLong();
                if(i == 0) arr[i]=curr;
                else arr[i]=curr+arr[i-1];
            }
        long ans=0;
        for(int i=1;i*i<=n;i++){
            if(n%i == 0){
                long max=0,min=Long.MAX_VALUE;
                for(int j=i-1;j<n;j += i){
                    if(j == i-1){
                        max=Math.max(max,arr[j]);
                        min=Math.min(min,arr[j]);
                    }
                else{
                    max=Math.max(max,Math.abs(arr[j]-arr[j-i]));
                    min=Math.min(min,Math.abs(arr[j]-arr[j-i]));
                }
        }
    ans=Math.max(max-min,ans);
    max=0;
    min=Long.MAX_VALUE;
    if(i != 1){
        int k=n/i;
        for(int j=k-1;j<n;j += k){
            if(j == k-1){
                max=Math.max(max,arr[j]);
                min=Math.min(min,arr[j]);
            }
        else {
            max=Math.max(max,Math.abs(arr[j]-arr[j-k]));
            min=Math.min(min,Math.abs(arr[j]-arr[j-k]));
        }
}
ans=Math.max(max-min,ans);
}
}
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