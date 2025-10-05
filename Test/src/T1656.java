import java.util.ArrayList;
import java.util.List;

public class T1656 {
    public static void main(String[] args) {
        //创建T1656对象
        T1656 t = new T1656();
        //创建orderedStream对象
        OrderedStream os = t.new OrderedStream(5);
        //调用insert方法
        List<String> ans = os.insert(3, "ccccc");
        //输出答案
        System.out.println(ans);
        ans = os.insert(1, "aaaaa");
        System.out.println(ans);
        ans = os.insert(2, "bbbbb");
        System.out.println(ans);
        ans = os.insert(5, "eeeee");
        System.out.println(ans);
        ans = os.insert(4, "ddddd");
        System.out.println(ans);


    }
    class OrderedStream {
        String[] arr;
        int ptr;
        public OrderedStream(int n) {
            //创建长度为n的数组
            arr = new String[n];
            //指针指向第一个位置
            ptr = 0;
        }

        public List<String> insert(int idKey, String value) {
            //将idKey-1位置赋值为value
            arr[idKey-1] = value;
            //创建答案序列
            List<String> ans = new ArrayList<>();
            //判断id是否等于ptr
            if(idKey-1 == ptr){
                //如果相等，则从ptr开始遍历数组，直到遇到空值
                while(ptr < arr.length && arr[ptr] != null){
                    ans.add(arr[ptr]);
                    ptr++;
                }
            }else return new ArrayList<>();
            return ans;
        }
    }
}
