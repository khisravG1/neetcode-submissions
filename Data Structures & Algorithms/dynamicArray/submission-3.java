class DynamicArray {
private int length;
    private int capacity;
    private int[] array;
    public DynamicArray(int capacity) {
        this.length = 0;
        this.capacity = capacity;
        this.array = new int[capacity];
    }
    public int[] getArray(){
        return array;
    }
    public int get(int i) {
        System.out.println(array[i]);
        return array[i];
    }

    public void set(int i, int n) {
        array[i] = n;
    }

    public void pushback(int n) {
        int[] newArray;
//        length++;
        if (length == capacity)
        {
//            length++;
//            capacity++;
//            newArray = new int[length];

//            for (int i = 0; i < array.length; i++)
//            {
//                newArray[i] = array[i];
//            }
//             array = newArray;


            resize();
        }
        array[length] = n;
        length++;
//        System.out.println(array);
    }

    public int popback() {
//        int[] newArray;
        int removed = array[length - 1];
//        length--;
//        newArray = new int[length];
//
//        for (int i = 0; i < length; i++)
//        {
//            newArray[i] = array[i];
//        }
//        array = newArray;

        length--;
        System.out.println(removed);
        return removed;
    }

    private void resize() {
        capacity *= 2;
        int[] newArray = new int[capacity];
        for (int i = 0; i < length; i++)
        {
            newArray[i] = array[i];
        }
        array = newArray;
    }

    public int getSize() {
        return length;
    }

    public int getCapacity() {
        return capacity;
    }
}

