import java.util.Arrays;

public class T406 {
    public static void main(String[] args) {
        int[][] people = {{7,0}, {7,1}, {6,1}, {5,0}, {5,2}, {4,4}};
        people = reconstructQueue(people);
        for (int i = 0; i < people.length; i++) {
            System.out.println(people[i][0] + " " + people[i][1]);
        }
    }
    public static int[][] reconstructQueue(int[][] people) {
        //[7,0], [7,1], [6,1], [5,0], [5,2], [4,4]
        Arrays.sort(people, (o1, o2) -> {
            //优先身高降序排列，身高相同，第二个数字小的排前面
            if (o2[0] - o1[0] == 0) {
                return o1[1] - o2[1];
            }else {
                return o2[0] - o1[0];
            }
        });
        for (int i = 0; i < people.length; i++) {
            if (people[i][1] != i) {
                //i位置会被覆盖，提前存一下
                int[] temp = people[i];
                //因为这个人要前移，所以这个人的位置空出来了，从people[i][1]的位置到i都得右移动
                //最前面的移动是people[people[i][1] + 1] = people[people[i][1]]
                for (int j = i; j > temp[1]; j--) {
                    people[j] = people[j - 1];
                }
                people[temp[1]] = temp;

            }
        }
        return people;
    }
}
