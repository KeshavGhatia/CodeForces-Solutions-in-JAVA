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
            int cnt=0;
            int[] arr=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=fs.nextInt();
            }
        int corr=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(k == 4){
                cnt=cnt+ ((arr[i]%2 == 0) ? 1 : 0);
            }
        if(arr[i]>=k && arr[i]%k == 0){
            corr=0;
            break;
        }
    else corr=Math.min(corr,k-arr[i]%k);
}
if(k==4){
    out.println(Math.min(corr,cnt>=2 ? 0 : 2-cnt));
}
else out.println(corr);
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