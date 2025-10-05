import java.util.ArrayList;
import java.util.List;

public class T207 {
    public static void main(String[] args) {

    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //存储有向图
        List<List<Integer>> graph = new ArrayList<>();
        //存储每个节点的入度
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            //有向图表示学习了某个课程后可以减少那些课程的入度
            graph.get(prerequisite[1]).add(prerequisite[0]);
            inDegree[prerequisite[0]]++;
        }
        //创建一个队列
        List<Integer> queue = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }
        while (!queue.isEmpty()) {
            int node = queue.removeFirst();
            for (int i : graph.get(node)) {
                inDegree[i]--;
                if (inDegree[i] == 0) {
                    //入队
                    queue.add(i);
                }
            }
        }
        for (int i : inDegree) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }
}
