public class T1812 {
    public static void main(String[] args) {

    }
    public boolean squareIsWhite(String coordinates) {
        //横纵坐标如果加起来是偶数就是黑色，反之是白色
        return ((coordinates.charAt(0) - 'a' + coordinates.charAt(1) - '1') % 2) == 1;
    }
}
