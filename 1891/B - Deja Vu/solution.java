import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            int q=fs.nextInt();
            long[] a=new long[n];
            for(int i=0;i<n;i++){
                a[i]=fs.nextLong();
            }
            int min=Integer.MAX_VALUE;
            for(int i=0;i<q;i++){
                int curr=fs.nextInt();
                if(curr<min){
                    min=curr;
                    for(int j=0;j<n;j++){
                        if(a[j]%(1<<curr)==0) a[j]+=(1<<(curr-1));
                    }
                }
            }
            for(int i=0;i<n;i++) out.print(a[i]+" ");
            out.println();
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