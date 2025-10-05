public class T135 {
    public static void main(String[] args) {
        int[] ratings = {1,2,2};
        T135 t135 = new T135();
        System.out.println(t135.candy(ratings));
    }
    //左一遍右一遍
    public int candy(int[] ratings) {
        if (ratings == null || ratings.length == 0) {
            return 0;
        }
        int[] candies = new int[ratings.length];
        candies[0] = 1;
        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }else {
                candies[i] = 1;
            }
        }
        int sum = candies[ratings.length - 1];
        for (int i = ratings.length - 2; i >= 0; i--) {
            //使用max是避免违背了第一种情况
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
                sum = sum + candies[i];
            }else {
                candies[i] = Math.max(candies[i], 1);
                sum = sum + candies[i];
            }
        }
        return sum;
    }
}
