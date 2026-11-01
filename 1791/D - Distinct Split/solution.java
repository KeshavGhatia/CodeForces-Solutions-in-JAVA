import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            String s=fs.next();
            int[] prefix=new int[n];
            int[] suffix=new int[n];
            HashSet<Character> mpp=new HashSet<>();
            prefix[0]=1;
            mpp.add(s.charAt(0));
            for(int i=1;i<n;i++){
                if(!mpp.contains(s.charAt(i))){
                    prefix[i]=prefix[i-1]+1;
                    mpp.add(s.charAt(i));
                }
            else prefix[i]=prefix[i-1];
        }
    suffix[n-1]=1;
    mpp.clear();
    mpp.add(s.charAt(n-1));
    for(int i=n-2;i >= 0;i--){
        if(!mpp.contains(s.charAt(i))){
            suffix[i]=suffix[i+1]+1;
            mpp.add(s.charAt(i));
        }
    else suffix[i]=suffix[i+1];
}
int ans=0;
for(int i=0;i<n-1;i++){
    ans=Math.max(prefix[i]+suffix[i+1],ans);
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