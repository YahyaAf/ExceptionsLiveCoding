import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Debbrefing {
    public static void main(String[] args) {
        Map<String,Integer> students = new HashMap<>();
        students.put("yahya",20);
        students.put("jawad",19);
        students.put("ahmed",9);
        students.put("mourad",2);

//        long test = students.values().stream().filter(s -> s<10).count();
        students.entrySet().stream().filter(s -> s.getValue()<10).forEach(System.out::println);



    }


}
