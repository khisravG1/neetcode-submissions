class LinkedList {
    class Node{
        Node next;
        int val;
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
        Node curr = head;
        int currIndx = 0;
        while (curr != null)
        {
            if (currIndx == index)
            {
                return curr.val;
            }
            curr = curr.next;
            currIndx++;
        }
        return -1;
    }

    public void insertHead(int val) {
        Node newHead = new Node(val);
        if (head == null)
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
            head = newTail;
            tail = head;
            return;
        }
        tail.next = newTail;
        tail = newTail;
    }

    public boolean remove(int index) {
        if(head == null)
        {
            return false;
        }
        Node curr = head;
        if(index == 0)
        {
            head = curr.next;
            if (head == null)
            {
                tail = null;
            }
            return true;
        }
        for (int i = 0; i < index - 1; i++)
        {
            if ((curr == null) || (curr.next ==null))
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
            tail.next = null;
            return true;
        }
        curr.next = curr.next.next;
        return true;
        
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> list = new ArrayList<>();
        Node curr = head;
        if (head == null)
        {
            return list;
        }
        list.add(curr.val);
        while(curr.next != null)
        {
            list.add(curr.next.val);
            curr = curr.next;
        }
        return list;
    }
}
