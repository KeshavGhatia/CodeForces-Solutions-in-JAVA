import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            Pair[] arr=new Pair[n];
            for(int i=0;i<n;i++){
                arr[i]=new Pair(fs.nextLong(),i,0);
            }
        Arrays.sort(arr,(a,b)-> Long.compare(b.val,a.val));
        long ans=0;
        int pos=0,i=0;
        while(i<n){
            pos++;
            ans += pos*2*arr[i].val;
            arr[i].pos=pos;
            i++;
            if(i<n){
                ans += pos*2*arr[i].val;
                arr[i].pos=(-pos);
                i++;
            }
    }
Arrays.sort(arr,(a,b)-> Long.compare(a.ind,b.ind));
out.println(ans);
out.print(0+" ");
for(int j=0;j<n;j++) out.print(arr[j].pos+" ");
out.println();
}
 
out.flush();
}
 
static class Pair{
    long val;
    long ind;
    long pos;
    Pair(long v,long i,long p){
        val=v;
        ind=i;
        pos=p;
    }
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