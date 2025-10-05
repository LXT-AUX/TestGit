public class T134 {
    public static void main(String[] args) {
        int[] gas = {1,2,3,4,5};
        int[] cost = {3,4,5,1,2};
        T134 t = new T134();
        System.out.println(t.canCompleteCircuit(gas, cost));

    }
    /*
    /如果totalGas > 0的情况下，
    假设还存在另外一个起点m > start是正确答案，
    由于从start开始currentGas从未变负，则start一定可以到达m，也一定可以环绕一圈，
    因为它的终点比m的终点还早。这样就与唯一性矛盾了。
    假设起点m < start是正确答案，由于前面已经验证了从m出发的 currentGas一定会变负
    在中途就停下了固也不可能
     */
    public int canCompleteCircuit1(int[] gas, int[] cost) {
        int n = gas.length;
        // 遍历每个加油站作为起始点
        for (int start = 0; start < n; start++) {
            // 初始化当前油量为起始加油站的油量
            int currentOil = gas[start];
            boolean canComplete = true;

            // 模拟从当前起始点出发，尝试环绕一圈
            for (int step = 0; step < n; step++) {
                // 计算当前所在加油站的索引
                int currentStation = (start + step) % n;
                // 计算下一个加油站的索引
                int nextStation = (start + step + 1) % n;
                // 判断是否有足够的油量到达下一个加油站
                if (currentOil < cost[currentStation]) {
                    // 油量不足，无法到达下一个加油站，标记为不能完成环绕
                    canComplete = false;
                    break;
                }
                // 更新当前油量：减去到达下一个加油站的消耗，再加上下一个加油站的油量
                currentOil = currentOil - cost[currentStation] + gas[nextStation];
            }
            // 如果可以完成环绕，返回当前起始点的索引
            if (canComplete) {
                return start;
            }
        }
        // 没有找到合适的起始点，返回 -1
        return -1;
    }
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0;
        int currentGas = 0;
        int start = 0;

        for (int i = 0; i < gas.length; i++) {
            // 计算总油量和总消耗
            totalGas += gas[i] - cost[i];
            // 计算从当前起始点出发的剩余油量
            currentGas += gas[i] - cost[i];

            // 如果当前剩余油量小于 0，说明从当前起始点出发无法完成一圈
            //currentGas用来筛选不可能出发的结点
            if (currentGas < 0) {
                // 更新起始点为下一个加油站
                start = i + 1;
                // 重置当前剩余油量
                currentGas = 0;
            }
        }

        // 如果总油量小于总消耗，说明无法完成一圈
        if (totalGas < 0) {
            return -1;
        }

        return start;
    }
}
