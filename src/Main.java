public class Main {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(56);
        list.add(30);
        list.add(40);
        list.add(70);
        list.delete(40);
        list.display();
        System.out.println(list.size());
    }
}
