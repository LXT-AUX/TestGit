import java.lang.module.FindException;
import java.util.ArrayList;
import java.util.List;

public class T3248 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<String>();
        list.add("Right");
        list.add("Down");
        System.out.println(finalPositionOfSnake(2, list));
    }
    public static int finalPositionOfSnake(int n, List<String> commands) {
        int location = 0;
        for (String s : commands) {
            if ("Right".equals(s)) {
                location = location + 1;
            } else if ("Left".equals(s)) {
                location = location - 1;
            } else if ("up".equals(s)) {
                location = location - n;
            } else {
                location = location + n;
            }
        }
        return location;
    }

}
