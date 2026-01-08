package lara;

import java.util.Arrays;
import java.util.Comparator;

public class CollectionTest {
    public static void main(String[] args) {

        String []x = {"xyz","test","cd","hello","abc","done"};
        System.out.println(Arrays.toString(x));
        Arrays.sort(x, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if(o1.compareTo(o2)>0){
                    return -1;
                }else if(o1.compareTo(o2)<0){
                    return 1;
                }else {
                    return 0;
                }
            }
        });
        System.out.println(Arrays.toString(x));
    }

}
