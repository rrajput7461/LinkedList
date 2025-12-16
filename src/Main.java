public class Main {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(56);
        list.add(70);
        list.insertAfter(56, 30);
        list.display();
    }
}
