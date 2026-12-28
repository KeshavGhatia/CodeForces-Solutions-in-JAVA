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
            for(int i=0;i<n;i++) arr[i]=fs.nextLong();
            int left=0,right=0;
            boolean possible=true;
            while(left <= right && right <= n){
                if(right == n || arr[left] != arr[right]){
                    int len=right-left;
                    if(len<2){
                        possible=false;
                        break;
                    }
                arr[left]=(long)right;
                for(int i=left+1;i<right;i++) arr[i]=(long)i;
                left=right;
            }
        right++;
    }
if(possible){
    for(long i : arr) out.print(i+" ");
    out.println();
}
else out.println(-1);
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