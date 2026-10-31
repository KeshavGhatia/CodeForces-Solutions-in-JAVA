import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            //List<long[]> list=new ArrayList<>();
            int n=fs.nextInt();
            long secmin=Long.MAX_VALUE;
            long min=Long.MAX_VALUE;
            long ans=0;
            for(int i=0;i<n;i++){
                int m=fs.nextInt();
                //list.add(new long[m]);
                long smin=Long.MAX_VALUE;
                long mi=Long.MAX_VALUE;
                for(int j=0;j<m;j++){
                    long curr=fs.nextLong();
                    if(curr<mi){
                        smin=mi;
                        mi=curr;
                    }
                else if(curr <= smin && curr >= mi) smin=curr;
 
                //list.get(i)[j]=fs.nextLong();
            }
        secmin=Math.min(secmin,smin);
        min=Math.min(min,mi);
        ans += smin;
        //Arrays.sort(list.get(i));
    }
ans -= secmin;
ans += min;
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