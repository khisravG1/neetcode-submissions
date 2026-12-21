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
        int currIdx = 0;
        Node curr = head;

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
        Node newHead = new Node(val);
        if(head == null)
        {
            head = newHead;
            tail = head;
            return;
        }

        newHead.next = head;
        head = newHead;
    }

    public void insertTail(int val) {
        Node newTail = new Node(val);
        if(tail == null)
        {
            tail = newTail;
            head = tail;
            return;
        }

        tail.next = newTail;
        tail = newTail;
    }

    public boolean remove(int index) {
        if (head == null)
        {
            return false;
        }

        if (index == 0)
        {
            if (head.next == null)
            {
                head = null;
                tail = head;
                return true;
            }
            head = head.next;
            return true;
        }

        Node curr = head;

        for (int i = 0; i < index -1; i++)
        {
            if (curr == null || curr.next == null)
            {
                return false;
            }
            curr = curr.next;
        }
        if (curr.next == tail)
        {
            tail = curr;
            curr.next = null;
            return true;
        }
        if (curr.next == null)
        {
            return false;
        }
        curr.next = curr.next.next;
        return true;

    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> list = new ArrayList<>();
        Node curr = head;
        while (curr != null)
        {
            list.add(curr.val);
            curr = curr.next;
        }
        return list;
    }
}
