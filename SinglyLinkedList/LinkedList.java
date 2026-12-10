import java.util.Objects;

public class LinkedList<T> {

    Node<T> head;
    Node<T> tail;

    public void addFirst(T element){

        Node<T>newNode = new Node<>(element);

        if(head == null){

            head = newNode;
            tail = newNode;
            return;


        }else{

            newNode.next = head;
            head = newNode;
        }


    }
    public void addLast(T element){

        Node<T> newNode = new Node<>(element);

        if(head == null){

            head = newNode;
            tail = newNode;
            return;

        }else{

            tail.next = newNode;
            tail = newNode;
        }

    }
    public T removeFirst(){


        if(head == null){

            return null;

        }else {

            T value = head.element;

            if(tail == head){

                head = tail = null;

            }else{

                head = head.next;

            }

            return value;
        }

    }
    public T removeLast(){

        if(head == null){

            return null;

        }else{

            Node<T> current = head;

            T value;

            if(tail == head){

                value = head.element;;
                tail = head = null;

            }else{

                while(current.next.next != null){

                    current = current.next;

                }
                value = tail.element;
                tail = current;
                current.next = null;


            }
            return value;

        }


    }
    public T getFirst(){

        if(head == null){

            return null;

        }

        return head.element;
    }
    public T getLast(){

        if(head == null){

            return null;
        }

        return tail.element;
    }
    public T get(int x){

        if(head == null){

            return null;

        }

        if(x < 0 || x >= size()){

            System.out.println("Invalid index");
            return null;
        }

        Node<T> current = head;

        while(x > 0){

            current = current.next;
            x--;
        }

        return current.element;




    }
    public int size(){

        int count = 0;

        Node<T> current = head;

        while(current != null){

            current = current.next;
            count++;
        }
        return count;

    }
    public boolean isEmpty(){

        if(head == null){

            return true;
        }

        return false;
    }
    public boolean contains(T element){

        if(head == null){

            return false;
        }

        Node<T> current = head;

        while(current != null){

            if(Objects.equals(current.element, element)){

                return true;

            }

            current = current.next;
        }

        return false;
    }
    public int indexOf(T element){

        if(head == null){

            return -1;
        }

        Node<T>current = head;

        int index = 0;

        while(current != null){

            if(Objects.equals(current.element,element)){

                return  index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }
    public void set(int index, T element){

        if(head == null){

            return;
        }

        if(index < 0 || index >= size()){

            System.out.println("Invalid index");
            return;
        }

        Node<T>current = head;

        while(index > 0){

            current = current.next;
            index--;
        }
        current.element = element;
    }
    public void insertAt(int index, T element){

        Node<T>newNode = new Node<>(element);

        if(head == null){

            head = tail = newNode;
            return;
        }

        if(index == 0){

            addFirst(element);
            return;
        }

        if(index < 0 || index > size()){

            System.out.println("Invalid index");
            return;
        }
        if(index == size()){

            addLast(element);
            return;
        }

        Node<T>current = head;

        while(index-1 > 0){

            current = current.next;
            index--;
        }
        newNode.next = current.next;
        current.next = newNode;

    }
    public void display(){

        if(head == null){

            System.out.println("List is empty");
            return;
        }

        Node<T> current = head;

        while(current != null){

            System.out.print(current.element + " -> ");

            current = current.next;
        }

        System.out.println("null");
    }
    public T removeAt(int index){

        if(head == null){

            return null;

        }

        if(index < 0 || index >= size()){

            System.out.println("Invalid index.");
            return null;
        }
        T value;

        if(index == 0){

            value = removeFirst();
            return value;

        }

        if(index == size()-1){

            value = removeLast();
            return value;
        }



        Node<T>current = head;

        while(index - 1 > 0){

            current = current.next;
            index--;
        }

        value = current.next.element;
        current.next = current.next.next;
        return value;

    }
    public void clear(){

        head = tail = null;
    }

}
