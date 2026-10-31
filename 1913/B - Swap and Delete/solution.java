import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            String s=fs.next();
            int cnt0=0,cnt1=0;
            for(int i=0;i<s.length();i++){
                if(s.charAt(i) == '1') cnt1++;
                else cnt0++;
            }
        int size=0,i=0;
        while(i<s.length()){
            if(s.charAt(i) == '1'){
                if(cnt0 == 0) break;
                cnt0--;
 
            }
        else if(s.charAt(i) == '0'){
            if(cnt1 == 0) break;
            cnt1--;
        }
    i++;
}
out.println(s.length()-i);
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