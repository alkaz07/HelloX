public class Cycles {
    static void main() {
//        exampleWhile();
//        exampleWhileTrue();
//        exampleFor();
        exampleForEach();
    }

    private static void exampleForEach() {
        int[] numbers = {12, 13, 19, 25, 88};
        int sum=0;
        for(int x: numbers){
            sum+=x;
            System.out.println("x = " + x);
            System.out.println("cumsum = " + sum);
        }
        System.out.println("total sum = " + sum);
    }

    private static void exampleFor() {
        int n=5;
        int sum=0;
//       int counter=0; //инициализация
//        while (counter < n){    //условие продолжения цикла
//            int x = Integer.parseInt(IO.readln("еще число "));
//            sum += x;
//            counter++;  //действия при переходе к следующему шагу цикла
//        }
        for (int counter = 0; counter < n; counter++) {
            int x = Integer.parseInt(IO.readln("еще число "));
            sum += x;
        }
        System.out.println("sum = " + sum);
    }

    private static void exampleWhileTrue() {
        int limit = 42;
        IO.println("вводите числа, пока не достигнете лимита");
        int sum = 0;
        long count=0;
        while (true) {
            int x = Integer.parseInt(IO.readln("еще число "));
            sum += x; //sum = sum + x;
            count++;
            if(sum >= limit)
                break;
        }
        System.out.println("sum = " + sum);
        System.out.println("count = " + count);
    }

    private static void exampleWhile() {
        int limit = 42;
        IO.println("вводите числа, пока не достигнете лимита");
        int sum = 0;
        long count=0;
        while (sum < limit) {
            int x = Integer.parseInt(IO.readln("еще число "));
            sum += x; //sum = sum + x;
            count++;
        }
        System.out.println("sum = " + sum);
        System.out.println("count = " + count);
    }
}
