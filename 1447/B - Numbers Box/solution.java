import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            int m=fs.nextInt();
            int num_of_neg=0,min=Integer.MAX_VALUE;
            int sum=0;
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    int curr=fs.nextInt();
                    if(curr<0){
                        sum += (-curr);
                        min=Math.min(min,-curr);
                        num_of_neg++;
                    }
                else{
                    min=Math.min(min,curr);
                    sum += curr;
                }
        }
}
        if(num_of_neg%2==0) out.println(sum);
        else{
            out.println(sum-2*min);
        }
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