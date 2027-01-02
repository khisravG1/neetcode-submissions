class LinkedList {
    class Node {
        int val;
        Node next;

        public Node(int val)
        {
            this.val = val;
        }
    }
    Node head;
    Node tail;
    public LinkedList() {
        this.head = null;
        this.tail = null;
    }

    public int get(int index) {
        Node curr = head;
        int currIdx = 0;
        if (curr == null || index < 0)
        {
            return -1;
        }
        while (curr != null)
        {
            if (currIdx == index)
            {
                return curr.val;
            }
            curr = curr.next;
            currIdx++;
        }
        return -1;
    }

    public void insertHead(int val) {
        Node newNode = new Node(val);
        if (head == null)
        {
            head = newNode;
            tail = head;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void insertTail(int val) {
        Node newNode = new Node(val);
        if (head == null)
        {
            head = newNode;
            tail = head;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public boolean remove(int index) {
        Node curr = head;
        if (curr == null || index < 0)
        {
            return false;
        }
        if (index == 0)
        {
            if (head.next == null)
            {
                head = null;
                tail = null;
                return true;
            }
            if (head.next == tail)
            {
                tail = head;
                head.next = null;
                return true;
            }
            head = head.next;
            return true;
        }
        for (int i = 0; i < index - 1; i++)
        {
            if (curr == null || curr.next == null)
            {
                return false;
            }
            curr = curr.next;
        }
        if (curr.next == null)
        {
            return false;
        }
        if (head.next == tail)
        {
            tail = curr;
            curr.next = null;
            return true;
        }
        curr.next = curr.next.next;
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> list = new ArrayList<Integer>();
        Node curr = head;
        while (curr != null)
        {
            list.add(curr.val);
            curr = curr.next;
        }
        return list;
    }
}
