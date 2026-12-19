public class Flowers {
    static void main() {
        String a = "G", b = "C", c = "V";
        int k = Integer.parseInt(IO.readln());
        for (int i = 0; i < k; i++) {
            String d = c;
            c = b;
            b = d;
            d = b;
            b = a;
            a = d;

        }
        IO.println(a+b+c);
    }
}
