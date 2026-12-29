
import java.util.HashMap;
import java.util.Map;

class Node {

    int key;

    int value;

    int frequency;

    Node prev;

    Node next;

    Node(int key, int value) {

        this.key = key;

        this.value = value;

        this.frequency = 1;
    }
}

class DoublyLinkedList {

    Node head;

    Node tail;

    int size;

    DoublyLinkedList() {

        head = new Node(-1, -1);

        tail = new Node(-1, -1);

        head.next = tail;

        tail.prev = head;

        size = 0;
    }

    
    public void addToHead(Node node) {

        Node nextNode = head.next;

        node.prev = head;

        node.next = nextNode;

        head.next = node;

        nextNode.prev = node;

        size++;
    }

   
    public void removeNode(Node node) {

        Node previousNode = node.prev;

        Node nextNode = node.next;

        previousNode.next = nextNode;

        nextNode.prev = previousNode;

        node.prev = null;

        node.next = null;

        size--;
    }

    
    public Node removeLRU() {

        if (size == 0) {

            return null;
        }

        Node lruNode = tail.prev;

        removeNode(lruNode);

        return lruNode;
    }

    public boolean isEmpty() {

        return size == 0;
    }
}

class LFUCache {

    private Map<Integer, Node> keyToNode;

    private Map<Integer, DoublyLinkedList> frequencyToList;

    private int capacity;

    private int minFrequency;

    public LFUCache(int capacity) {

        this.capacity = capacity;

        keyToNode = new HashMap<>();

        frequencyToList = new HashMap<>();

        minFrequency = 0;
    }

    
    private void increaseFrequency(Node node) {

        int frequency = node.frequency;

        DoublyLinkedList currentList =
            frequencyToList.get(frequency);

        currentList.removeNode(node);

        if (currentList.isEmpty()) {

            frequencyToList.remove(frequency);

            if (minFrequency == frequency) {

                minFrequency++;
            }
        }

        node.frequency++;

        DoublyLinkedList newList =
            frequencyToList.get(node.frequency);

        if (newList == null) {

            newList = new DoublyLinkedList();

            frequencyToList.put(node.frequency, newList);
        }

        newList.addToHead(node);
    }

    public int get(int key) {

        if (!keyToNode.containsKey(key)) {

            return -1;
        }

        Node node = keyToNode.get(key);

        increaseFrequency(node);

        return node.value;
    }

    public void put(int key, int value) {

        if (capacity == 0) {

            return;
        }

       
        if (keyToNode.containsKey(key)) {

            Node node = keyToNode.get(key);

            node.value = value;

            increaseFrequency(node);

            return;
        }

      
        if (keyToNode.size() == capacity) {

            DoublyLinkedList list =
                frequencyToList.get(minFrequency);

            Node lruNode = list.removeLRU();

            keyToNode.remove(lruNode.key);

            if (list.isEmpty()) {

                frequencyToList.remove(minFrequency);
            }
        }

        
        Node newNode = new Node(key, value);

        DoublyLinkedList list =
            frequencyToList.get(1);

        if (list == null) {

            list = new DoublyLinkedList();

            frequencyToList.put(1, list);
        }

        
        list.addToHead(newNode);

        keyToNode.put(key, newNode);

        
        minFrequency = 1;
    }
}
