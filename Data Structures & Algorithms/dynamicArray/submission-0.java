class DynamicArray {
    private int size;
    private int[] dynamicArray;

    public DynamicArray(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException  ("Capacity must be greater than 0.");
        }
        else {
            dynamicArray = new int[capacity];
            size = 0;
        }
    }

    public int get(int i) {
        return dynamicArray[i];
    }

    public void set(int i, int n) {
        dynamicArray[i] = n;
    }

    public void pushback(int n) {
        if (size == dynamicArray.length) {
            resize();
            dynamicArray[size] = n;
            size++;
        } else {
            dynamicArray[size] = n;
            size++;
        }
    }

    public int popback() {
        int value = dynamicArray[size - 1];
        size--;
        return value;
    }

    private void resize() {
        int [] resized_Array = new int [dynamicArray.length * 2];

        for (int i = 0; i < dynamicArray.length; i++) {
            resized_Array[i] = dynamicArray[i];
        }
        dynamicArray = resized_Array;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return dynamicArray.length;
    }
}
