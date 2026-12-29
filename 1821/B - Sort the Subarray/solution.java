import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            long[] a=new long[n];
            long[] b=new long[n];
            for(int i=0;i<n;i++){
                a[i]=fs.nextLong();
            }
        for(int i=0;i<n;i++){
            b[i]=fs.nextLong();
        }
    int ansleft=0,ansright=(a[0] != b[0])? 0 : -1,left=0,right=0;
    boolean flag=a[0] != b[0]? true : false;
    for(int i=1;i<n;i++){
        if(b[i] >= b[i-1]) right++;
        else{
            left=i;
            right=i;
            flag=false;
        }
    if(a[i] != b[i]) flag=true;
    if(flag){
        if((right-left)>=(ansright-ansleft)){
            ansleft=left;
            ansright=right;
        }
}
}
ansleft++;
ansright++;
out.println(ansleft + " " + ansright);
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