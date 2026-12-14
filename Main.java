import java.lang.reflect.Array;
import java.util.Arrays;
public class Main{
    public static void main(String[] args){
        int[] max = {0, 0};
        for(int n = 1; n <= 1000000; n++){
            int[] a = {n, 1};
            if(a[0] == 1){
                if(a[1] > max[1]){
                    max = new Array([n, a[1]]);
                }
            }
        }
    }
}
