import java.util.HashMap;
import java.util.HashSet;

public class T3232 {
    public static void main(String[] args) {

    }
    public boolean canAliceWin(int[] nums) {
        int sum = 0;
        int sum1 = 0;
        for (int num : nums) {
            if (num >= 10) {
               sum1 = sum1 + num;
            }else {
                sum = sum + num;
            }
        }
        return sum1 != sum;
    }
}
