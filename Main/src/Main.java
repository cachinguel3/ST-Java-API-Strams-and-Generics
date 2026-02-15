import java.util.Random;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {
        var value = Stream.of("Maria", "João", "Marcio", "Luana", "Leandro", "Marcia")
                .peek(System.out::println) //peek é usado para debug
                .filter(name -> name.endsWith("a"))
                        .toList();

        System.out.println(value);
    }

//    public static void main(String[] args) {
//        var value1 = Stream.generate(() -> new Random().nextInt())
//                .limit(5)
//                .toArray(Integer[]::new);
//
//
//        for (var v : value1) {
//            System.out.println(v);
//        }
//        System.out.println("---------------------------");
//
//        var value2 = IntStream.generate(() -> new Random().nextInt())
//                .limit(5).toArray();
//
//
//        for (var v : value2) {
//            System.out.println(v);
//        }
//    }
}
