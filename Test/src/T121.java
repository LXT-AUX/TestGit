public class T121 {
    public static void main(String[] args) {

    }
    public int maxProfit(int[] prices) {
        int max = 0;
        int min = prices[0];
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < min) {
                min = prices[i];
            } else
                max = Math.max(max, prices[i] - min);
        }
        return max;
    }
    public int maxProfit1(int[] prices) {
        int pre = prices[0], ans = 0;
        for (int price : prices) {
            //计算当前差值和历史差值谁最大
            ans = Math.max(ans, price - pre);
            //更新历史最小值
            pre = Math.min(pre, price);
        }
        return ans;
    }
    public int MaxProfit(int[] prices) {
        int maxMoney = 0;//最大利润
        int slowIndex = 0;//慢指针
        int fastIndex = 1;//快指针
        int lastIndex = prices.length - 1;//最后索引
        while(fastIndex <= lastIndex){
            int money = prices[fastIndex] - prices[slowIndex];
            if(money > maxMoney){
                maxMoney = money;
            }
            if(money<0){
                slowIndex = fastIndex;
            }
            fastIndex++;
        }
        return maxMoney;
    }
}
