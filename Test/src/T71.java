import java.util.ArrayDeque;
import java.util.Deque;

public class T71 {
    public String simplifyPath(String path) {
        // 分割路径为片段
        String[] parts = path.split("/");
        Deque<String> stack = new ArrayDeque<>();

        for (String part : parts) {
            if ("..".equals(part)) {
                while (!stack.isEmpty()) {
                    stack.pop();
                }
            }else if (!".".equals(part) && !part.isEmpty()) {
                stack.push(part);
            }
        }
        // 拼接结果
        if (stack.isEmpty()) {
            return "/";
        }
        StringBuilder res = new StringBuilder();
        while (!stack.isEmpty()) {
            res.insert(0, "/" + stack.pop());
        }
        return res.toString();
    }
    public static void main(String[] args) {
        T71 t = new T71();
        System.out.println(t.simplifyPath("/home/user/Documents/../Pictures"));
    }
}
