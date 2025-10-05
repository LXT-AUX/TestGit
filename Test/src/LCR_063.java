import java.util.List;

public class LCR_063 {
    public static void main(String[] args) {
        List<String> dictionary = List.of("cat", "bat", "rat");
        String sentence = "the cattle was rattled by the battery";
        LCR_063 lcr_063 = new LCR_063();
        String ans = lcr_063.replaceWords1(dictionary, sentence);
        System.out.println(ans);
    }
    public static String replaceWords(List<String> dictionary, String sentence) {
        int length = sentence.length();
        int word_length;
        StringBuilder ans = new StringBuilder();
        //循环遍历字符串
        for(int i = 0; i < length;) {
            StringBuilder sb = new StringBuilder();
            //得到单词
            while (i < length && sentence.charAt(i) != ' ') {
                sb.append(sentence.charAt(i));
                i++;
            }
            word_length = sb.length();
            //移过空格
            i++;
            int min_same = Integer.MAX_VALUE;
            int index = -1;
            int current_index = -1;
            //遍历dictionary
            for(String s : dictionary) {
                current_index++;
                int size = s.length();
                int count = 0;
                if (word_length < size) {
                    continue;
                }
                for (int j = 0; j < size; j++) {
                    if(s.charAt(j) == sb.charAt(j)) {
                        count++;
                        continue;
                    }
                    break;
                }
                if (count == size && count < min_same) {
                    index = current_index;
                    min_same = count;
                }
            }
            if (index == -1) {
                //没有词根
                ans.append(sb);
                ans.append(" ");
            }else {
                ans.append(dictionary.get(index));
                ans.append(" ");
            }
        }
        ans.deleteCharAt(ans.length() - 1);
        return ans.toString();
    }
    class TrieNode {
        //a-z哪个位置存了数据就代表哪条路有路径
        TrieNode[] children;
        boolean isEnd;
        public TrieNode() {
            children = new TrieNode[26];
        }
    }
    public void insert(TrieNode root, String word) {
        TrieNode node = root;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            //创建TrieNode
            if (node.children[index] == null) {
                //在对应位置放入TrieNode，例如如果是c就放在第三个位置
                node.children[index] = new TrieNode();
                //同时让前缀树向下走一层
                node = node.children[index];
            }else {
                node = node.children[index];
            }
        }
        //到达单词末尾，标记
        node.isEnd = true;
    }
    public String search(TrieNode root, String word) {
        TrieNode node = root;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            if (node.children[index] == null) {
                return word;
            }else {
                node = node.children[index];
                //判断是否到了单词末尾
                if (node.isEnd) {
                    return word.substring(0, i + 1);
                }
            }
        }
        return word;
    }
    public String replaceWords1(List<String> dictionary, String sentence) {
        TrieNode root = new TrieNode();
        //构建前缀树
        for (String word : dictionary) {
            insert(root, word);
        }
        String[] words = sentence.split(" ");
        //遍历words
        for (int i = 0; i < words.length; i++) {
            words[i] = search(root, words[i]);
        }
        return String.join(" ", words);
    }
}
