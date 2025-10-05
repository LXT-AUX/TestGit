import java.util.*;

public class T49_TimeOut {
    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> list = groupAnagrams(strs);
        for (List<String> strings : list) {
            System.out.println(strings);
        }
    }
    public static List<List<String>> groupAnagrams(String[] strs) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList(strs));
        List<List<String>> res = new ArrayList<>();
        if (strs.length == 0) return res;
        if (strs.length == 1) {
            res.add(Collections.singletonList(strs[0]));
            return res;
        }
        //创建集合存储操作过的元素
        List<String> listed = new ArrayList<>();
        for (int i = 0; i < strs.length; i++) {
            if (listed.contains(strs[i])) continue;
            String s = strs[i];
            int count = 0;
            List<String> temp = new ArrayList<>();
            temp.add(s);
            //创建迭代器
            Iterator<String> iterator = list.listIterator();
            while (iterator.hasNext()){
                String next = iterator.next();
                if (isAnagram(next,s)){
                    if (next.equals(s)) {
                        if (count == 0) {
                            iterator.remove();
                            count++;
                        }
                    }else {
                        iterator.remove();
                        temp.add(next);
                        listed.add(next);
                    }
                }
            }
            res.add(temp);
        }
        return res;
    }

    private static boolean isAnagram(String s, String str) {
        //判断是否为空
        if (s == null || str == null) return false;
        char[] chars = s.toCharArray();
        char[] chars1 = str.toCharArray();
        //判断长度是否一样
        if (chars.length != chars1.length) return false;
        Arrays.sort(chars);
        Arrays.sort(chars1);
        return Arrays.equals(chars, chars1);
    }

}


