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
    void insertAfter(T key, T data) {
        Node<T> temp = head;
        while (temp != null && !temp.data.equals(key))
            temp = temp.next;

        if (temp != null) {
            Node<T> node = new Node<>(data);
            node.next = temp.next;
            temp.next = node;
        }
    }
}
