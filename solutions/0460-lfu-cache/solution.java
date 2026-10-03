import java.util.*;
class LFUCache {
    class Node
    {
        int key;
        int val;
        int freq;
        Node prev,next;
        Node(int key,int val)
        {
            this.key=key;
            this.val=val;
            this.freq=1;
        }
    }
    class DLL
    {
        Node head=new Node(0,0);
        Node tail=new Node(0,0);
        int size=0;
        DLL()
        {
            head.next=tail;
            tail.prev=head;
        }
        void add(Node node){
            node.prev=head;
            node.next=head.next;
            head.next.prev=node;
            head.next=node;
            size++;
        }
        void remove(Node node)
        {
            node.prev.next=node.next;
            node.next.prev=node.prev;
            size--;
        }
        Node removeLast(){
            if(size>0)
            {
                Node node=tail.prev;
                remove(node);
                return node;
            }
            return null;
        }
    }
    Map<Integer,Node> keymap=new HashMap<>();
    Map<Integer,DLL> freqmap=new HashMap<>();
    int capacity;
    int minfreq;
    public LFUCache(int capacity) {
        this.capacity=capacity;
    }
    
    public int get(int key) {
        if(!keymap.containsKey(key))
        return -1;
        Node node=keymap.get(key);
        update(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        if(capacity==0)
        return ;
        if(keymap.containsKey(key))
        {
            Node node=keymap.get(key);
            node.val=value;
            update(node);
            return;
        }
        if(keymap.size()==capacity)
        {
            DLL list=freqmap.get(minfreq);
            Node removed=list.removeLast();
            keymap.remove(removed.key);
        }
        Node node =new Node(key,value);
        keymap.put(key,node);

        minfreq=1;
        freqmap.putIfAbsent(1,new DLL());
        freqmap.get(1).add(node);
    }
    private void update(Node node)
    {
        int freq=node.freq;
        DLL list=freqmap.get(freq);
        list.remove(node);
        if(freq==minfreq&&list.size==0)
        {
            minfreq++;
        }
        node.freq++;
        freqmap.putIfAbsent(node.freq,new DLL());
        freqmap.get(node.freq).add(node);
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
