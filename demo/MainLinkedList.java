import SulthanLibrary.linkedlist.SulthanLinkedList;

public class MainLinkedList {
    public static void main(String[] args) {
        SulthanLinkedList<String> list = new SulthanLinkedList<>();

        list.add("A");
        list.add("B");
        list.add("C");

        System.out.println("List content      : " + list);
        System.out.println("Size              : " + list.size());
        System.out.println("First             : " + list.getFirst());
        System.out.println("Last              : " + list.getLast());
        System.out.println("getAt(1)          : " + list.getAt(1));
        System.out.println("Empty             : " + list.isEmpty());

        list.addFirst("Z");
        System.out.println("After addFirst(Z) : " + list);

        list.insertAt(2, "X");
        System.out.println("After insertAt(2) : " + list);

        System.out.println("contains(B)       : " + list.contains("B"));
        System.out.println("indexOf(C)        : " + list.indexOf("C"));

        System.out.println("delete(B)         : " + list.delete("B") + " -> " + list);
        System.out.println("delete(Q)         : " + list.delete("Q"));

        list.delete("Z");
        list.delete("C");
        System.out.println("After head/tail rm: " + list);

        list.clear();
        System.out.println("After clear       : size=" + list.size() + ", empty=" + list.isEmpty());

        list.add("new");
        System.out.println("Reused list       : " + list);

        try {
            list.getAt(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Expected exception: " + e.getMessage());
        }

        SulthanLinkedList<Integer> numbers = new SulthanLinkedList<>();
        numbers.add(10);
        numbers.add(20);
        System.out.println("Integer list      : " + numbers + ", contains(10)=" + numbers.contains(10));
    }
}
