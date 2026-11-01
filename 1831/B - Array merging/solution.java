import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
 
        while (t-- > 0) {
            int n=fs.nextInt();
            int[] a=new int[n];
            int[] b=new int[n];
            HashMap<Integer,Integer> mpp=new HashMap<>();
            HashMap<Integer,Integer> mp=new HashMap<>();
            for(int i=0;i<n;i++) a[i]=fs.nextInt();
            for(int i=0;i<n;i++) b[i]=fs.nextInt();
            int curr=a[0],cntcurr=0;
            for(int i=0;i<n;i++){
                if(curr == a[i]) cntcurr++;
                else {
                    mpp.put(curr,Math.max(mpp.getOrDefault(curr,0),cntcurr));
                    cntcurr=1;
                    curr=a[i];
                }
        }
    mpp.put(curr,Math.max(mpp.getOrDefault(curr,0),cntcurr));
    curr=b[0];
    cntcurr=0;
    for(int i=0;i<n;i++){
        if(curr == b[i]) cntcurr++;
        else {
            mp.put(curr,Math.max(mp.getOrDefault(curr,0),cntcurr));
            cntcurr=1;
            curr=b[i];
        }
}
mp.put(curr,Math.max(mp.getOrDefault(curr,0),cntcurr));
int max=0;
for(int i : mpp.keySet()){
    max=Math.max(max,mpp.get(i)+mp.getOrDefault(i,0));
}
for(int i : mp.keySet()){
    max=Math.max(max,mp.get(i)+mpp.getOrDefault(i,0));
}
out.println(max);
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