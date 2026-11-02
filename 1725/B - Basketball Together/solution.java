import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        //final sol
        //jbdasc 
        //dnmx
        int t = 1;
        while (t-- > 0) {
            int N=fs.nextInt();
            long D=fs.nextLong();
            long[] arr=new long[N];
            for(int i=0;i<N;i++) arr[i]=fs.nextLong();
            Arrays.sort(arr);
            long left=0,right=(long)N-1,ans=0;
            while(left<=right){
                long need=(D/arr[(int)right]);
                if((left+need)<=right) left+=need;
                else break;
                ans++;
                right--;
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