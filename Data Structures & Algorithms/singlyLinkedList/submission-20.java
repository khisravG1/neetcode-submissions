class LinkedList {
    class Node{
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
        head = null;
        tail = head;
    }

    public int get(int index) {
        Node curr = head;
        if (curr == null)
        {
            return -1;
        }
        int currIdx = 0;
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
        Node node = new Node(val);
        if (head == null)
        {
            head = node;
            tail = head;
            return;
        }
        node.next = head;
        head = node;
    }

    public void insertTail(int val) {
        Node node = new Node(val);
        if (head == null)
        {
            head = node;
            tail = head;
            return;
        }
        tail.next = node;
        tail = node;
    }

    public boolean remove(int index) {
        if (index < 0 || head == null)
        {
            return false;
        }
        Node curr = head;
        if (index == 0)
        {
            if (head.next != null)
            {
                head = curr.next;
                return true;
            }
            head = null;
            tail = head;
            return true;
        }

        // Node curr;
        int currIdx = 0;
        for (int i = 0; i < index - 1; i++)
        {
            if (curr == null || curr.next == null)
            {
                return false;
            }
            curr = curr.next;
            currIdx++;
        }
        if (curr.next == null)
        {
            return false;
        }
        if (curr.next == tail)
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
        while(curr != null)
        {
            list.add(curr.val);
            curr = curr.next;
        }
        return list;
    }
}
