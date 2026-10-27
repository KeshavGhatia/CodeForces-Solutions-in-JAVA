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
            for(int i=0;i<n;i++){
                arr[i]=fs.nextLong();
            }
            boolean possible=true;
            long cnt=0;
            for(int i=n-1;i>0;i--){
                while((arr[i] !=0 || arr[i-1]!=0) && arr[i]<=arr[i-1]){
                    arr[i-1]/=2;
                    cnt++;
                }
                if(arr[i]==0 || (arr[i-1]==0 && i!=1)){
                    possible=false;
                    break;
                }
            }
            if(!possible) out.println(-1);
            else out.println(cnt);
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