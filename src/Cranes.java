public class Cranes {
    static void main() {
        final int s = Integer.parseInt(IO.readln("Сколько сделали журавликов?\n"));
        int a = s/6, b = s/3*2;
        IO.println("Петя:"+a+" Катя: "+b+" Серёжа: "+a);
    }
}
