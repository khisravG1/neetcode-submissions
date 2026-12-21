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
        tail = null;
    }

    public int get(int index) {
        if (head == null)
        {
            return -1;
        }
        int currIndx = 0;
        Node currNode = head;
        while (currNode != null)
        {
            if (currIndx == index)
            {
                return currNode.val;
            }
            currNode = currNode.next;
            currIndx++;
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
        Node newTail = new Node(val);
        if (tail == null)
        {
            tail = newTail;
            head = tail;
            return;
        }
        tail.next = newTail;
        tail = newTail;
    }

    public boolean remove(int index) {
    if (head == null || index < 0)
    {
        return false;
    }

    if (index == 0)
    {
        head = head.next;

        if (head == null)
        {
            tail = null;
        }

        return true;
    }

    Node curr = head;

    for (int i = 0; i < index - 1; i++)
    {
        if (curr.next == null)
        {
            return false;
        }

        curr = curr.next;
    }

    if (curr.next == null)
    {
        return false;
    }

    if (curr.next == tail)
    {
        tail = curr;
    }

    curr.next = curr.next.next;

    return true;
}

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> values = new ArrayList<>();
        if (head == null)
        {
            return values;
        }
        Node curr = head;
        values.add(curr.val);
        while (curr.next != null)
        {
            curr = curr.next;
            values.add(curr.val);
        }
        return values;
    }
}
