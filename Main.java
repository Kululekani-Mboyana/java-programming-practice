//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    LinkedList<Integer> list = new LinkedList<>();

    list.addLast(10);
    list.addLast(20);
    list.addLast(30);
    list.addLast(40);
    list.addLast(50);

    System.out.println("Original list:");
    list.display();

    System.out.println("\nRemoved: " + list.removeAt(0));
    list.display();

    System.out.println("\nRemoved: " + list.removeAt(2));
    list.display();

    System.out.println("\nRemoved: " + list.removeAt(list.size() - 1));
    list.display();

    System.out.println("\nInvalid removal:");
    System.out.println(list.removeAt(-1));
    list.display();
}
