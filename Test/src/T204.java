import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class T204 {
    public static void main(String[] args) {
        System.out.println(new T204().countPrimes(46));
        System.out.println(new T204().countPrimes2(46));
    }
    //埃及筛
    public int countPrimes(int n) {
        int[] isPrime = new int[n];
        Arrays.fill(isPrime,1);
        for (int i = 2; i < n; i++) {
            //判断是否为质数
            if (isPrime[i] == 1) {
                for (int j = i + i; j < n; j += i) {
                    isPrime[j] = 0;
                }
            }
        }
        //统计质数个数
        int res = 0;
        for (int i = 2; i < n; i++) {
            if (isPrime[i] == 1) {
                res++;
            }
        }
        return res;
    }
    //线性筛
    public int countPrimes2(int n) {
        List<Integer> primes = new ArrayList<Integer>();
        int[] isPrime = new int[n];
        Arrays.fill(isPrime, 1);
        for (int i = 2; i < n; i++) {
            if (isPrime[i] == 1) {
                primes.add(i);
            }
            //循环用质数表乘以当前元素
            for (int j = 0; j < primes.size() && i * primes.get(j) < n; j++) {
                isPrime[i * primes.get(j)] = 0;
                if (i % primes.get(j) == 0) {
                    break;
                }
            }
        }
        return primes.size();
    }
}
