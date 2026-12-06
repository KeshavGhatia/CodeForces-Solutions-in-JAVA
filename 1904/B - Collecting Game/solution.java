import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            long[] ans=new long[n];
            Pair[] a=new Pair[n];
            for(int x=0;x<n;x++){
                a[x]=new Pair(x,fs.nextLong(),0);
            }
        Arrays.sort(a,(x,y)-> Long.compare(x.val,y.val));
        int i=0,j=i+1;
        long sum=a[i].val;
        while(i<n && j<n){
            if(sum >= a[j].val) sum += a[j].val;
            else{
                a[i].ans=j-1;
                i=j;
                sum += a[i].val;
            }
        j++;
    }
if(j == n) a[i].ans=j-1;
int last=0;
for(int x=0;x<n;x++){
    if(a[x].ans != 0) last=a[x].ans;
    ans[a[x].ind]=last;
}
for(int x=0;x<n;x++) out.print(ans[x]+" ");
out.println();
}
 
out.flush();
}
static class Pair{
    int ind;
    long val;
    int ans;
    Pair(int i,long v,int a){
        ind=i;
        val=v;
        ans=a;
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