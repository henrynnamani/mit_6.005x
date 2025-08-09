import java.util.List;
import java.util.ArrayList;

class New {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<Integer>();
        
        int n = 3;

        while(n != 1) {
            list.add(n);

            if(n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
        }

        list.add(n);
    }
}