class LRUCache {
    private int capacity;
    Map<Integer, Node> cache;

    static class Node{
        int key, value;
        Node prev, next;

        Node(int key, int value){
            this.key = key;
            this.value = value;

        }

    } 

    Node head = new Node(-1, -1);
    Node tail = new Node(-1, -1);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>();

        head.next = tail;
        tail.prev = head;
        
    }

    void insertNode(Node newNode){
        newNode.next = head.next;
        newNode.prev = head;

        head.next.prev = newNode;
        head.next = newNode;
        

    }

    void deleteNode(Node node){
        Node nextNode = node.next;
        Node prevNode = node.prev;

        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }
    
    public int get(int key) {
        if(cache.containsKey(key)){
            Node getNode = cache.get(key);
            int ans = getNode.value;

            deleteNode(getNode);
            insertNode(getNode);
            
            return ans;
        }

        return -1;
    }
    
    public void put(int key, int value) {
        if(!cache.containsKey(key)){
            if(cache.size() == capacity){
            cache.remove(tail.prev.key);
            deleteNode(tail.prev);

            }
        }
        

        if(cache.containsKey(key)){
            Node getKeyNode = cache.get(key);
            deleteNode(getKeyNode);

        }

        Node newNode = new Node(key, value);
        insertNode(newNode);

        cache.put(key, newNode);
        
    }
}
