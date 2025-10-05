public class T860 {
    public static void main(String[] args) {
        T860 t = new T860();
        int[] bills = {5,5,5,10,5,5,20,20,20};
        System.out.println(t.lemonadeChange(bills));
    }
    public boolean lemonadeChange(int[] bills) {
        int five_number = 0;
        int ten_number = 0;
        int twenty_number = 0;
        for (int i = 0; i < bills.length; i++) {
            if (bills[i] == 5) {
                five_number++;
            }else if (bills[i] == 10) {
                if (five_number <= 0) {
                    return false;
                }
                //付出5块收取十块
                ten_number++;
                five_number--;
            }else {
                //如果一张五块没有肯定不行
                if (five_number <= 0) {
                    return false;
                }
                //如果有一张以上五块，判断十块数量优先十块找零
                if (ten_number >= 1) {
                    ten_number--;
                    five_number--;
                    twenty_number++;
                }else {
                    five_number = five_number - 3;
                    twenty_number++;
                }
            }
        }
        return true;
    }
}
