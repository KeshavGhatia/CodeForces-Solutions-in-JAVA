import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            List<long[]> list=new ArrayList<>();
            int n=fs.nextInt();
            for(int i=0;i<n;i++){
                int m=fs.nextInt();
                list.add(new long[m]);
                for(int j=0;j<m;j++){
                    list.get(i)[j]=fs.nextLong();
                }
                Arrays.sort(list.get(i));
            }
            long secmin=Long.MAX_VALUE;
            long min=Long.MAX_VALUE;
            long ans=0;
            for(long[] arr : list){
                min=Math.min(min,arr[0]);
                secmin=Math.min(secmin,arr[1]);
                ans+=arr[1];
            }
            ans-=secmin;
            ans+=min;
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