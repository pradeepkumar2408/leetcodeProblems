class Node{
    int data;
    int key;
    Node prev;
    Node next;

    Node(int key, int data){
    this.data = data;
    this.key = key;
    this.prev = null;
    this.next = null;
    }
}
class LRUCache {
    int n;
    Map<Integer, Node> mp = new HashMap<>();
    Node head = null;
    Node tail = null;
    public LRUCache(int capacity) {
        n = capacity;
    }
    
    public void update(Node node){
        if(head == node && head.next != null){
            head = head.next;
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
        if(tail == node) return;
        else{
            node.prev.next = node.next;
            node.next.prev = node.prev;
            tail.next = node;
            node.prev = tail;
            node.next = null;
            tail = node;
        }
    }

    public int get(int key) {
        if(mp.containsKey(key)){
            Node node = mp.get(key);
            update(node);
            return mp.get(key).data;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(mp.containsKey(key)){
            mp.get(key).data = value;
            update(mp.get(key));
        }else{
            Node  temp = new Node(key, value);
            if(head == null){
                head = temp;
                tail = head;
            }else{
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
            }
            mp.put(key, temp);
            if(mp.size() > n){
                mp.remove(head.key);
                head = head.next;
            }
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */