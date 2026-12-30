import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            long k=fs.nextLong();
            int[][] a=new int[n][n];
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=fs.nextInt();
            int top=0,bottom=n-1;
            long cnt=0;
            while(top<=bottom){
                int x=n;
                if(top==bottom) x=n/2;
                for(int i=0;i<x;i++) if(a[top][i]!=a[bottom][n-i-1]) cnt++;
                top++;
                bottom--;
            }
            if(cnt>k) out.println("NO");
            else out.println(((n%2==0) && ((k-cnt)%2!=0))? "NO" : "YES");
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