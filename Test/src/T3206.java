public class T3206 {
    public static void main(String[] args) {
        int[] colors = {0,0,1};
        System.out.println(numberOfAlternatingGroups(colors));

    }
    public static int numberOfAlternatingGroups(int[] colors) {
        int count = 0;
        if (colors.length < 3) {
            return 0;
        }
        int n = colors.length;
        //特判环形情况
        if ((colors[n - 2] - colors[n - 1] != 0) && (colors[n - 1] - colors[0] != 0)) {
            count++;
        }
        if ((colors[n - 1] - colors[0] !=0) && (colors[0] - colors[1] != 0)) {
            count++;
        }
        //储存上一次两个颜色的位置
        int[] arr = new int[]{-1, -1};
        for (int i = 0; i < n; i++) {
            if (i >= 2) {
                if(colors[i] == 0) {
                    if (arr [1] == i - 1 && arr[0] == i - 2) {
                        count++;
                    }
                }else {
                    if (arr [0] == i - 1 && arr[1] == i - 2)
                        count++;
                }

            }
            //计算应填入的位置
            int location = (colors[i] + 1) / 2;
            arr[location] = i;
        }
        return count;
    }
    public int numberOfAlternatingGroups1(int[] colors) {
        int n = colors.length;
        int res = 0;
        for (int i = 0; i < n; i++) {
            if (colors[i] != colors[(i - 1 + n) % n] && colors[i] != colors[(i + 1) % n]) {
                res += 1;
            }
        }
        return res;
    }

}
