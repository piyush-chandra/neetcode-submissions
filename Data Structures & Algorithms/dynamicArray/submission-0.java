class DynamicArray {
    private int[] arr; 
    private int size;
    private int capacity;
    public DynamicArray(int capacity) {
        this.arr = new int[capacity];
        this.size = 0;
        this.capacity = capacity;
    }

    public int get(int i) {
        return arr[i];
    }

    public void set(int i, int n) {
        arr[i] = n;
    }

    public void pushback(int n) {
        if (size == capacity) {
            resize();
        }
        arr[size] = n;
        size++; 
    }

    public int popback() {
         size--;
        int ele = arr[size];
        return ele;
    }

    public void resize() {
        capacity = capacity * 2;
        int[] temp = new int[capacity];
        int i =0;
        for(int a : arr){
            temp[i] = a;
            i++;
        }
        arr = temp;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }
}
