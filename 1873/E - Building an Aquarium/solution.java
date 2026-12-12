import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            long x=fs.nextLong();
            long[] a=new long[n];
            long min=Long.MAX_VALUE;
            for(int i=0;i<n;i++){
                a[i]=fs.nextLong();
                min=Math.min(min,a[i]);
            }
            Arrays.sort(a);
        long hmin=1,hmax=min+x;
        while(hmin <= hmax){
            long mid=(hmin+(hmax-hmin)/2);
            if(trappin_rain_water(mid,a,x,n)){
                hmin=mid+1;
            }
        else hmax=mid-1;
    }
out.println(hmax);
}
 
out.flush();
}
static boolean trappin_rain_water(long h,long[] a,long x,int n){
    long cnt=0;
    for(int i=0;i<n;i++){
        if(a[i]>=h) break;
        cnt+=h-a[i];
    }
if(cnt <= x) return true;
else return false;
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