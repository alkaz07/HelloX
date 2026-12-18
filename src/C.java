import java.util.Objects;

public class C {
    static void main() {
//        A.main();
//        B.main();
        final String hello = "hello";
        String s = IO.readln("введите строку " + hello + " ");
        if (s.equals(hello)) {
            System.out.println("вы и правда ввели " + s);
        } else {
            System.out.println("хм");
        }
        int a = Integer.parseInt(IO.readln("Введите большее число\n"));
        int b = Integer.parseInt(IO.readln("Введите меньшее число\n"));
        if (a > b){
            IO.println("Хороший мальчик(или девочка)");
        }
        else{
            IO.println("Последний шанс");
            a = Integer.parseInt(IO.readln("Введите большее число опять\n"));
            b = Integer.parseInt(IO.readln("Введите меньшее число опять\n"));
            if (a > b){
                IO.println("Ладно, хороший мальчик(или девочка)");
            }
            else IO.println("PROGRAM OVER");
        }
    }
}
