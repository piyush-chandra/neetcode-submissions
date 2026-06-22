class LinkedList {
    int size;
    Node head;
    public LinkedList() {
        this.size = 0;
    }

    public int get(int index) {
        if(index > size-1){
            return -1;
        }
        Node currNode = head;
        int counter = 0;
        while(counter < index){
            currNode = currNode.nextNode;
            counter++;
        }
        return currNode.value;
    }

    public void insertHead(int val) {
        Node node = new Node(val);
        if(head == null){
            head = node;
        }
        else{
            node.nextNode= head;
            head = node;
        }
        size++;
    }

    public void insertTail(int val) {
        Node node = new Node(val);
        Node currNode = head;
        if(head == null){
            head = node;
            size++;
            return;
        }
        while(currNode.nextNode != null){
            currNode = currNode.nextNode;
        }
        currNode.nextNode = node;
        size++;
    }

    public boolean remove(int index) {
        if(index > size-1){
            return false;
        }
        
        if(size == 1){
            head = null;
            size--;
            return true;
        }

        Node currNode = head;
        int counter = 0;

        //handling head removal
        if(index ==0){
            head = head.nextNode;
            size--;
            return true;
        }

        while(counter < index-1){
            currNode = currNode.nextNode;
            counter++;
        }
        //if it is not a tail
        if(currNode.nextNode.nextNode != null){
            currNode.nextNode = currNode.nextNode.nextNode;
        }
        else{
            currNode.nextNode = null;
        }
        size--;
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> arr = new ArrayList<>();
        Node currNode = head;
        while(currNode != null){
            arr.add(currNode.value);
            currNode = currNode.nextNode;
        }
        return arr;
    }

    static class Node{
        int value;
        Node nextNode;
        Node(int value){
            this.value = value;
        }
    }
}
