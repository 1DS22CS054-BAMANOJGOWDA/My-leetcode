import java.util.HashMap;
import java.util.Map;

class Node {

    int key;

    int value;

    Node prev;

    Node next;

    Node(int key, int value) {

        this.key = key;

        this.value = value;
    }
}

class LRUCache {

    private Map<Integer, Node> map;

    private Node head;

    private Node tail;

    private int capacity;

    public LRUCache(int capacity) {

        this.capacity = capacity;

        map = new HashMap<>();

        head = new Node(-1, -1);

        tail = new Node(-1, -1);

        
        head.next = tail;

        tail.prev = head;
    }

    
    private void removeNode(Node node) {

        Node previousNode = node.prev;

        Node nextNode = node.next;

        previousNode.next = nextNode;

        nextNode.prev = previousNode;
    }

   
    private void addToHead(Node node) {

        Node nextNode = head.next;

        node.prev = head;

        node.next = nextNode;

        head.next = node;

        nextNode.prev = node;
    }

    
    private void moveToHead(Node node) {

        removeNode(node);

        addToHead(node);
    }

    public int get(int key) {

        if (!map.containsKey(key)) {

            return -1;
        }

        Node node = map.get(key);

        moveToHead(node);

        return node.value;
    }

    public void put(int key, int value) {

        
        if (map.containsKey(key)) {

            Node node = map.get(key);

            node.value = value;

            moveToHead(node);

            return;
        }

        
        Node newNode = new Node(key, value);

        addToHead(newNode);

        map.put(key, newNode);

        
        if (map.size() > capacity) {

            
            Node lruNode = tail.prev;

            removeNode(lruNode);

            map.remove(lruNode.key);
        }
    }
}