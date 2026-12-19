public class Prince_and_dragon {
    static void main() {
        int n = Integer.parseInt(IO.readln()), m = Integer.parseInt(IO.readln()), k = Integer.parseInt(IO.readln()), hits = 0;
        if(n > k || n >= m){
            for (hits++; m != 0; hits++) {
                m -= n;
                IO.println(m);
                if(m <= 0)
                    break;
                m += k;
                IO.println(m);
            }
            IO.println(hits);
        }
        else{
            IO.println("NO");
        }
    }
}
