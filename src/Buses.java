public class Buses {
    static void main() {
        String crashes = "No crash";
        int heght = Integer.parseInt(IO.readln("Высота автобуса: ")), n = Integer.parseInt(IO.readln("Количество мостов: "));
        for (int k = 0; k < n; k++){
            int x = Integer.parseInt(IO.readln());
            if(x <= heght && crashes.equals("No crash")){
                crashes = "Crash "+(k+1);
            }
        }
        IO.println(crashes);
    }
}
