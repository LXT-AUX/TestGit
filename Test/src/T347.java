import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class T347 {
    public static void main(String[] args) {

    }
    public int[] topKFrequent(int[] nums, int k) {
        //创建map第一次遍历存储num出现次数
        Map<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        //创建优先队列，根据map的value排序，越大的元素越在尾部，越小的元素越在顶部
        //即最小堆
        PriorityQueue<Integer> pq=new PriorityQueue<>((a, b)->map.get(a)-map.get(b));
        //遍历map，将key放入优先队列
        for(int key:map.keySet()) {
            pq.add(key);
            //如果优先队列的大小大于k，则将顶部元素移除
            if(pq.size()>k){
                pq.poll();
            }
        }
        //将优先队列中的元素放入res，并返回
        int[] res=new int[k];
        for(int i=0;i<k;i++){
            res[i]=pq.poll();
        }
        return res;
    }
}
