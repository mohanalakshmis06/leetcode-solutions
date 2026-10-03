/*
The Conflict: Why a standard HashSet fails here
If you just use a normal HashSet, insert() and remove() take O(1) time. However, getRandom() is impossible to do in O(1). Why? Because a hash map distributes items randomly across internal memory buckets with gaps in between. To pick a truly random index, you would have to convert the set into an array first, which takes \(O(N)\) linear time.
To achieve pure O(1) for everything, this solution pairs a HashMap with a dynamic array (ArrayList):
• The ArrayList (list): Stores the actual values sequentially. Since they are packed tightly with no gaps, we can pick a random index instantly in O(1) time.
• The HashMap (map): Maps each value to its exact index inside the ArrayList (Value -> Index). This allows us to find where an item lives in the array instantly.


REMOVING

Line-by-Line Execution Trace
Line 1: int index = map.get(val);
• What it does: It looks up our value (50) inside the HashMap to find out exactly where it sits in the array.
• Behind the scenes: The map returns 0. So, index = 0.
• Current State: No changes to memory yet.
Line 2: list.set(index, list.get(list.size() - 1));
• What it does: It grabs the very last element in the array and overwrites the item we want to delete.
• Behind the scenes:
	• list.size() - 1 is 3 - 1 = 2.
	• The element at index 2 is 70.
	• It uses .set(0, 70) to overwrite index 0 with 70.
• Current State:
	• list becomes [70, 60, 70] (Notice that 70 now appears twice, and 50 is gone!)
Line 3: map.put(list.get(index), index);
• What it does: Since the last element (70) just moved to a brand-new home position (index 0), we must update its address record inside our map registry.
• Behind the scenes: list.get(0) is 70. It updates the map entry for 70 to point to index 0.
• Current State:
	• map updates from {50: 0, 60: 1, 70: 2} to {50: 0, 60: 1, 70: 0}.
Line 4: list.remove(list.size() - 1);
• What it does: Now that the element 70 is safely copied to the front, the duplicate entry at the very end of the array is no longer needed. We cut/pop it off.
• Behind the scenes: It removes the item at index 2. Removing the last item from an ArrayList takes pure O(1) time because no elements have to slide over.
• Current State:
	• list becomes [70, 60].
Line 5: map.remove(val);
• What it does: Finally, we wipe the deleted number (50) completely from our map registry.
• Behind the scenes: It deletes the key 50.
• Current State:
	• map becomes {60: 1, 70: 0}.

*/

class RandomizedSet {

    private ArrayList<Integer> list;
    private Map<Integer,Integer> map;

    public RandomizedSet() {
        list=new ArrayList<>();
        map=new HashMap<>();
    }

    public boolean search(int val)
    {
        return map.containsKey(val);
    }
    
    public boolean insert(int val) {
        if(search(val)) return false;
        list.add(val);
        map.put(val,list.size()-1);
        return true;
    }
    
    public boolean remove(int val) {
        if(!search(val)) return false;

        int index=map.get(val);
        list.set(index,list.get(list.size()-1));
        map.put(list.get(index),index);
        list.remove(list.size()-1);
        map.remove(val);
        return true;
    }
    
    public int getRandom() {
        Random rand=new Random();
        return list.get(rand.nextInt(list.size()));
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */
