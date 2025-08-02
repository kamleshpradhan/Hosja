import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args){

        List<Integer> l1 = new ArrayList<>();
        l1.add(0);
        l1.add(1);
        System.out.println(l1);
        for(int i = 0;i<=5 ;i++){
            l1.add(l1.get(i) + l1.get(i+1));
        }
        System.out.println(l1);
    }

}
