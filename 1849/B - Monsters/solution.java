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
            Pair[] arr=new Pair[n];
            int[] ans=new int[n];
            int x=0;
            for(int i=0;i<n;i++){
                long curr=fs.nextLong();
                if(curr%k == 0) arr[i]=new Pair(i,(long)k);
                else arr[i]=new Pair(i,(curr%k));
            }
        Arrays.sort(arr,Comparator.comparingLong((Pair y)-> y.val).reversed().thenComparingLong(y->y.ind));
        for(Pair i : arr){
            ans[x++]=i.ind+1;
        }
    for(int i=0;i<n;i++){
        out.print(ans[i]+" ");
    }
out.println();
}
 
out.flush();
}
static class Pair{
    int ind;
    long val;
    Pair(int i,long v){
        ind=i;
        val=v;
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