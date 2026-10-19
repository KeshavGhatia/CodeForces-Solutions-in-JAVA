import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = 1;
        t = fs.nextInt();
        while (t-- > 0) {
            int dx=fs.nextInt();
            int dy=fs.nextInt();
            int x1=fs.nextInt();
            int y1=fs.nextInt();
            int x2=fs.nextInt();
            int y2=fs.nextInt();
            HashSet<Pair> st=new HashSet<>();
            for(int i=-1;i <= 1;i += 2){
                for(int j=-1;j <= 1;j += 2){
                    st.add(new Pair(x1+(dx*i),y1+(dy*j)));
                    st.add(new Pair(x1+(dy*i),y1+(dx*j)));
                }
            }
            int cnt=0;
            for(int i=-1;i <= 1;i += 2){
                for(int j=-1;j <= 1;j += 2){
                    if(st.contains(new Pair(x2+(dx*i),y2+(dy*j)))) cnt++;
                    if(dx!=dy && st.contains(new Pair(x2+(dy*i),y2+(dx*j)))) cnt++;
                }
            }
            out.println(cnt);
        }
 
out.flush();
}
record Pair(int x,int y){}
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