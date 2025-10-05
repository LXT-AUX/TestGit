import java.util.PriorityQueue;

public class T295 {
    public static void main(String[] args) {
         //生成内部类
        MedianFinder1 medianFinder = new T295().new MedianFinder1();
        medianFinder.addNum(-1);
        System.out.println(medianFinder.findMedian());
        medianFinder.addNum(-2);
        System.out.println(medianFinder.findMedian());
        medianFinder.addNum(-3);
        System.out.println(medianFinder.findMedian());
        medianFinder.addNum(-4);
        System.out.println(medianFinder.findMedian());
        medianFinder.addNum(-5);
        System.out.println(medianFinder.findMedian());
    }
    class MedianFinder {
        //动态优先队列，存储列表中较小的半边元素
        PriorityQueue<Integer> maxHeap;
        //动态优先队列，存储列表中较大的半边元素
        PriorityQueue<Integer> minHeap;
        //记录当前元素个数
        int count;
        public MedianFinder() {
            //a是待插入的元素，如果a较大，a放在前面，优先出队列
            maxHeap = new PriorityQueue<>((a, b) -> b - a);
            //a是待插入的元素，如果a较小，a放在前面，优先队列
            minHeap = new PriorityQueue<>((a, b) -> a - b);
            count = 0;
        }

        public void addNum(int num) {
            count++;
            //maxHeap装count/2个元素，minHeap装count - count/2个元素
            if (count == 1) {
                //将数据装入maxHeap
                maxHeap.add(num);
            }else if (count % 2 == 0) {
                //偶数个元素，maxHeap和minHeap元素个数应该相同
                //判断当前元素和minHeap的堆顶元素的大小，首先判断minHeap是否为空，为空则比较当前元素和maxHeap栈顶元素，大的值放入minHeap
                if (minHeap.isEmpty()) {
                    //对应只添加了一个元素的情况，比较与第一个元素的大小
                    if (num > maxHeap.peek()) {
                        //待加入的元素大，直接添加进较大一组
                        minHeap.add(num);
                    }else {
                        //待加入的元素小，将maxHeap的堆顶元素弹出，放入minHeap，将待加入的元素放入maxHeap
                        minHeap.add(maxHeap.poll());
                        maxHeap.add(num);
                    }
                }else {
                    //对应数据个数为4 6 8的情况，此时maxHeap应和minHeap元素个数相同，但minHeap此时多一个元素
                    if (num < minHeap.peek()) {
                        //待加入的元素小，直接添加进较小一组
                        maxHeap.add(num);
                    }else {
                        //待加入的元素大，将minHeap的堆顶元素弹出，放入maxHeap，将待加入的元素放入minHeap
                        maxHeap.add(minHeap.poll());
                        minHeap.add(num);
                    }
                }
            }else {
                //奇数个元素，maxHeap元素个数应比minHeap少一个，除了count为1的特殊情况
                if (num < maxHeap.peek()) {
                    minHeap.add(maxHeap.poll());
                    maxHeap.add(num);
                }else {
                    minHeap.add(num);
                }
            }
        }

        public double findMedian() {
            //特判count为1的情况
            if (count == 1) {
                return maxHeap.peek();
            }else if (count % 2 == 0) {
                return (maxHeap.peek() + minHeap.peek()) / 2.00000;
            }else {
                //比如三个数字，中位数是count/2 + 1，即第2个数字,maxHeap的堆顶元素是第count/2个数字,所以返回minHeap的堆顶元素
                return minHeap.peek();
            }
        }
    }
    //重写代码，让maxHeap在count为奇数时候多装一点
    class MedianFinder1 {
        //动态优先队列，存储列表中较小的半边元素
        PriorityQueue<Integer> maxHeap;
        //动态优先队列，存储列表中较大的半边元素
        PriorityQueue<Integer> minHeap;
        //记录当前元素个数
        int count;
        public MedianFinder1() {
            //a是待插入的元素，如果a较大，a放在前面，优先出队列
            maxHeap = new PriorityQueue<>((a, b) -> b - a);
            //a是待插入的元素，如果a较小，a放在前面，优先队列
            minHeap = new PriorityQueue<>((a, b) -> a - b);
            count = 0;
        }

        public void addNum(int num) {
            count++;
            //maxHeap装count/2个元素，minHeap装count - count/2个元素
            if (count == 1) {
                //将数据装入maxHeap
                maxHeap.add(num);
            }else if (count % 2 == 0) {
                //偶数个元素，maxHeap和minHeap元素个数应该相同，应该让minHeap多装一个元素
                if (num < maxHeap.peek()) {
                    //此时num更小应该加入较小队列，所以先排除较小队列的最大元素
                    minHeap.add(maxHeap.poll());
                    maxHeap.add(num);
                }else {
                    //此时num更大直接加入较大队列即可
                    minHeap.add(num);
                }
            }else {
                //奇数个元素，maxHeap元素个数应比minHeap少一个，除了count为1的特殊情况
                //判断num和较大堆的最小元素谁大
                if (num > minHeap.peek()) {
                    //如果num更大，则先排除较大队列的最小元素，再添加num
                    maxHeap.add(minHeap.poll());
                    minHeap.add(num);
                }else {
                    //如果num更小，则直接加入较小队列
                    maxHeap.add(num);
                }
            }
        }

        public double findMedian() {
            if (count % 2 == 0) {
                return (maxHeap.peek() + minHeap.peek()) / 2.00000;
            }else {
                //比如三个数字，中位数是count/2 + 1，即第2个数字,maxHeap的堆顶元素是第count/2个数字,所以返回minHeap的堆顶元素
                return maxHeap.peek();
            }
        }
    }
}
