/*
Instead of sorting all elements by frequency, we can use two data structures:

Dictionary → stores the frequency of every number.
Min Heap → keeps only the k most frequent elements.

The Pair contains:

First → frequency
Second → number

The heap is ordered by frequency:

a.First - b.First So the element with the smallest frequency stays at the top.

If the heap has fewer than k elements, add it.
Otherwise, add the new element and remove the smallest-frequency element.

After processing all unique elements, the heap contains the k most frequent elements.
*/
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> freq=new HashMap<>();
        for(int n:nums)
        {
            freq.put(n,freq.getOrDefault(n,0)+1);
        }
        PriorityQueue<int[]> q=new PriorityQueue<>((a,b)->
        {
            if(a[0]!=b[0])
                return Integer.compare(a[0],b[0]);
            return Integer.compare(a[1],b[1]);
        });
        for(Map.Entry<Integer,Integer> entry: freq.entrySet())
        {
            int[] newpair=new int[]{entry.getValue(),entry.getKey()};
            if(q.size()<k)
            {
                q.offer(newpair);
            }
            else
            {
                q.offer(newpair);
                q.poll();
            }
        }
        int[] res=new int[k];
        int idx=0;
        while(!q.isEmpty())
        {
            res[idx++]=q.poll()[1];
        }
        return res;
    }
}
