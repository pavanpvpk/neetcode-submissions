class LRUCache {

    private int maxCapacity;
    Map<Integer, ListNode> hashTable;

    ListNode head;
    ListNode tail;

    public LRUCache(int capacity) {

        this.maxCapacity = capacity;
        hashTable = new HashMap<>();

        head = new ListNode();
        tail = new ListNode();

        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {

        if(!hashTable.containsKey(key)) {
            return -1;
        }

        ListNode node = hashTable.get(key);

        moveToHead(node);

        return node.value;
    }
    
    public void put(int key, int value) {

        if(!hashTable.containsKey(key)) {

            ListNode node = new ListNode();
            node.key = key;
            node.value = value;

            addToFront(node);

            hashTable.put(key, node);

            if(hashTable.size() > maxCapacity) {

                removeLRUEntry();
            }
        } else {
            ListNode node = hashTable.get(key);
            node.value = value;
            moveToHead(node);
        }
    }


    private void addToFront(ListNode newNode) {
        ListNode temp = head.next;
        newNode.next = temp;
        newNode.prev = head;

        temp.prev = newNode;
        head.next = newNode;
    }

    private void removeLRUEntry() {
        ListNode tail = popTail();
        hashTable.remove(tail.key);
    }

    private ListNode popTail(){
        ListNode node = tail.prev;
        removeFromEnd(node);
        return node;
    }

    private void removeFromEnd(ListNode node) {
        ListNode savedPrev = node.prev;
        ListNode savedNext = node.next;

        savedPrev.next = savedNext;
        savedNext.prev = savedPrev;
    }

    private void moveToHead(ListNode node) {
        removeFromEnd(node);
        addToFront(node);
    }


    class ListNode {

        int key;
        int value;

        ListNode next;
        ListNode prev;
    }
}
