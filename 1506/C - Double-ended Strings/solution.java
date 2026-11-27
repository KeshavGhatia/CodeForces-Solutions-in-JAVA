import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            String a=fs.next();
            String b=fs.next();
            int maxlen=0;
            for(int i=0;i<a.length();i++){
                int currlen=0,x=i;
                for(int j=0;j<b.length();j++){
                    if(x >= a.length()) break;
                    if(a.charAt(x) == b.charAt(j)){
                        currlen++;
                        x++;
                    }
                else{
                    j-=currlen;
                    currlen=0;
                    x=i;
                }
            maxlen=Math.max(maxlen,currlen);
        }
}
out.println((a.length()+b.length())-2*maxlen);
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