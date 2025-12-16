class LinkedList<T> {
    Node<T> head;

    void add(T data) {
        Node<T> node = new Node<>(data);
        if (head == null) {
            head = node;
            return;
        }
        Node<T> temp = head;
        while (temp.next != null)
            temp = temp.next;
        temp.next = node;
    }

    void display() {
        Node<T> temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null)
                System.out.print("->");
            temp = temp.next;
        }
        System.out.println();
    }
    void popLast() {
        if (head == null)
            return;

        if (head.next == null) {
            head = null;
            return;
        }

        Node<T> temp = head;
        while (temp.next.next != null)
            temp = temp.next;

        temp.next = null;
    }

}
