class LinkedList<T extends Comparable<T>> {
    Node<T> head;
    void addSorted(T data) {
        Node<T> node = new Node<>(data);
        if (head == null || head.data.compareTo(data) > 0) {
            node.next = head;
            head = node;
            return;
        }
        Node<T> temp = head;
        while (temp.next != null && temp.next.data.compareTo(data) < 0)
            temp = temp.next;
        node.next = temp.next;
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
}
