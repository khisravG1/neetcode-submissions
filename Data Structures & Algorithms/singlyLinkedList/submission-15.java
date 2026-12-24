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
        tail = null;
        head = tail;
    }

    public int get(int index) {
        if (index < 0 || head == null)
        {
            return -1;
        }

        int currIDX = 0;
        Node curr = head;

        while (curr != null)
        {
            if (currIDX == index){return curr.val;}
            curr = curr.next;
            currIDX++;
        }
        return -1;
    }

    public void insertHead(int val) {
        Node node = new Node(val);
        if(head == null)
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
        if(head == null)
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
        if(index == 0)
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
        for (int i = 0; i < index - 1; i ++)
        {
            if (curr == null || curr.next == null)
            {
                return false;
            }
            curr = curr.next;
        }
        if(curr.next == tail)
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
