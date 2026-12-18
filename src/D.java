public class D {
    static void main() {
        int a = 0, b = 0;
        a = Integer.parseInt(IO.readln("Введите первое число\n"));
        b = Integer.parseInt(IO.readln("Введите второе число\n"));
        IO.println("a+b= "+(a+b));
        IO.println("a-b= "+(a-b));
        IO.println("a*b= "+(a*b));
        IO.println("a/b= "+(a/b));
        IO.println("a%b= "+(a%b));
        double c = a;
        IO.println(b/c);
    }
}
