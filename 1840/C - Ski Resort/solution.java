import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            long k=fs.nextLong();
            long q=fs.nextLong();
            long[] arr=new long[n];
            for(int i=0;i<n;i++){
                arr[i]=fs.nextLong();
            }
        int left=0,right=0;
        long x=0,tot=0,cnt=0;
 
        while(right<n){
            if(arr[right] > q){
                x=(long)(right-left);
                if(x >= k){
                    tot=x*(x+1)/2;
                    cnt += tot-(x*(k-1)-((k-1)*(k-2)/2));
                }
            left=right+1;
        }
    right++;
}
if(right == n){
    x=(long)(right-left);
    if(x >= k){
        tot=x*(x+1)/2;
        cnt += tot-(x*(k-1)-((k-1)*(k-2)/2));
    }
}
out.println(cnt);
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