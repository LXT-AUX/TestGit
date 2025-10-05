public class T3208_TimeOut {
    public static void main(String[] args) {
        int[] colors = {0, 1, 1};
        int k = 3;
        System.out.println(numberOfAlternatingGroups(colors, k));
        System.out.println(numberOfAlternatingGroups1(colors, k));

    }

    public static int numberOfAlternatingGroups(int[] colors, int k) {
        int n = colors.length;
        int count = 0;
        outLoop:
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < k - 1; j++) {
                if (colors[(i - j + n) % n] == colors[(i - j - 1 + n) % n])
                    continue outLoop;
            }
            count++;
        }
        return count;
    }

    public static int numberOfAlternatingGroups1(int[] colors, int k) {
        int n = colors.length;
        int count = 0;
        int res = 0;
        for (int i = 1; i < n + k - 1; i++) {
            if (colors[i % n] != colors[(i - 1 + n) % n]) {
                count++;
            } else {
                count = 0;
            }
            if (count >= k - 1) {
                res++;
            }
        }
        return res;
    }
}
