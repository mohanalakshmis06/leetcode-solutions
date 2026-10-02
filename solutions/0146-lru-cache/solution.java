class LRUCache {
    private static class Node{
        int key;
        int val;
        Node prev,next;
        Node(int key, int val)
        {
            this.key=key;
            this.val=val;
        }
    }
    private final int capacity;
    private final Map<Integer,Node> map;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        this.map=new HashMap<>((int) (capacity/0.75f)+1);
        this.head=new Node(-1,-1);
        this.tail=new Node(-1,-1);
        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        Node node=map.get(key);
        if(node==null)
        {
            return -1;
        }
        moveTotail(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        Node node=map.get(key);
        if(node!=null)
        {
            node.val=value;
            moveTotail(node);
            return;
        }
        if(map.size()==capacity)
        {
            Node lru=head.next;
            removeNode(lru);
            map.remove(lru.key);
        }
        Node newnode=new Node(key, value);
        addNode(newnode);
        map.put(key,newnode);
    }
    private void addNode(Node node)
    {
        node.prev=tail.prev;
        node.next=tail;
        tail.prev.next=node;
        tail.prev=node;
    }
    private void removeNode(Node node)
    {
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }
    private void moveTotail(Node node)
    {
        removeNode(node);
        addNode(node);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
