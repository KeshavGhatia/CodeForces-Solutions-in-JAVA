import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        int t = fs.nextInt();
        int[] primes=new int[30000];
        List<Integer> list=new ArrayList<>();
        for(int i=2;i<30000;i++){
            if(primes[i] == 0){
                list.add(i);
                for(int j=2*i;j<30000;j += i) if(j%i == 0) primes[j]=1;
            }
    }
while (t-- > 0) {
    int d=fs.nextInt();
    int first_prime=0;
    int sec_prime=0;
    for(int i : list){
        if(first_prime == 0){
            if(i-1 >= d) first_prime=i;
        }
    else if(sec_prime == 0){
        if(i-first_prime >= d) sec_prime=i;
    }
else break;
}
out.println(first_prime*sec_prime);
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