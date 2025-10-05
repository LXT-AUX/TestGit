import java.util.ArrayList;
import java.util.List;

public class T729 {
    class MyCalendar {
        private static final List<int[]> list = new ArrayList<>();
        public MyCalendar() {

        }
        public boolean book(int startTime, int endTime) {
            for (int[] arr : list) {
                if (startTime < arr[1] && arr[0] < endTime){
                    return false;
                }
            }
            list.add(new int[]{startTime, endTime});
            return true;
        }
    }

    public static void main(String[] args) {
        MyCalendar myCalendar = new T729().new MyCalendar();
        System.out.println(myCalendar.book(47, 50)); // returns true
        System.out.println(myCalendar.book(33, 41)); // returns true
        System.out.println(myCalendar.book(39, 45)); // returns false
        System.out.println(myCalendar.book(33, 42)); // returns false
        System.out.println(myCalendar.book(25, 32)); // returns true
        System.out.println(myCalendar.book(26, 35)); // returns false
        System.out.println(myCalendar.book(19, 25)); // returns true

    }
}
