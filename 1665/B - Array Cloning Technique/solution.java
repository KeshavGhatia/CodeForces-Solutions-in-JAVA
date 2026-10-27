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
            HashMap<Long,Long> mpp=new HashMap<>();
            for(int i=0;i<n;i++){
                arr[i]=fs.nextLong();
                mpp.put(arr[i],(long)mpp.getOrDefault(arr[i],(long)0)+1);
            }
            long max=0;
            for(long i : mpp.values()) max=Math.max(max,i);
            long not_cloned=n-max;
            
            long ans=0;
            while(not_cloned!=0){
                if(not_cloned<=max){
                    ans+=not_cloned+1;
                    not_cloned=0;
                }
                else{
                    ans+=max+1;
                    not_cloned-=max;
                    max*=2;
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