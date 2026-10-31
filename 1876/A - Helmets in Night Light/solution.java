import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
 
        int t = fs.nextInt();
        while (t-- > 0) {
            int n=fs.nextInt();
            int p=fs.nextInt();
            int[] ar=new int[n];
            int[] br=new int[n];
            for(int i=0;i<n;i++){
                ar[i]=fs.nextInt();
            }
        for(int i=0;i<n;i++){
            br[i]=fs.nextInt();
        }
    Pair[] arr=new Pair[n];
    for(int i=0;i<n;i++){
        arr[i]=new Pair(ar[i],br[i]);
    }
Arrays.sort(arr,(x,y)-> Integer.compare(x.b,y.b));
int left=0,right=1;
long cost=(long)(p);
while(right<n && left<right){
    if(arr[left].b<p){
        if((right+arr[left].a)>n){
            cost += (long)((long)arr[left].b*(n-right));
            right=n;
        }
    else{
        right += arr[left].a;
        cost += (long)((long)arr[left].a*arr[left].b);
    }
left++;
}
else{
    cost += (long)(n-right)*(long)(p);
    right=n;
}
}
out.println(cost);
}
 
out.flush();
}
 
static class Pair{
    int a;
    int b;
    Pair(int x,int y){
        a=x;
        b=y;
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