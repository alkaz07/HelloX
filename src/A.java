public class A {
    static void main() {
        IO.println("куку");
        IO.print("sss");
        IO.println("qqqq");
        String s = "Hello";
        int a = 168, b = 2;
        float c = 1.5F; // можно, но зачем?
        double d = 1.5;
        boolean flag = (c == d);
        char ch = '"';
        //Вывод значений разных переменных
        IO.println(s);
        IO.println("s = " + s);
        System.out.println(s);
        System.out.println("s = " + s);
        System.out.println("a = " + a);
        System.out.println(a+b);
        System.out.println("a+b = " + a+b);
        System.out.println("(a+b) = " + (a+b));
        System.out.println("flag = " + flag);
        //ввод 1: только строк
        s = IO.readln("введите строку");
        System.out.println("s = " + s);
        System.out.println("s.length() = " + s.length());
        a = Integer.parseInt(IO.readln("Введите число"));
        d = Double.parseDouble(IO.readln("Введите дробное число"));
        System.out.println(a+" "+d);
    }
}
