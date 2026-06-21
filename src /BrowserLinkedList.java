import java.util.*;

public class BrowserLinkedList<E> implements Iterable<E>{

    private static class Node<E>{
        E data;
        Node<E> prev;
        Node<E> next;

        Node(E data, Node<E> prev, Node<E> next){
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
    }

    private int size;
    private Node<E> head;
    private Node<E> tail;

    public BrowserLinkedList(){
        clear();
    }

    public void clear(){
        head = new Node<>(null, null, null);
        tail = new Node<>(null, head, null);
        head.next = tail;
        size = 0;
    }

    public int size(){
        return size;
    }

    public void addFirst(E element){
        insertBetween(element, head, head.next);
    }

    public E removeFirst(){
        if(size==0){
            throw new NoSuchElementException();
        }
        return remove(head.next);
    }

    public E getFirst(){
        if(size==0)
            throw new NoSuchElementException();
        return head.next.data;
    }

    private void insertBetween(E element, Node<E> prev, Node<E> next){
        Node <E> newNode = new Node<>(element, prev, next);
        prev.next = newNode;
        next.prev = newNode;
        size++;
        modCount++;
    }

    private E remove(Node<E> node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
        modCount++;
        return node.data;
    }

    public Iterator<E> iterator(){
        return new LinkedListIterator();
    }

    private class LinkedListIterator implements Iterator<E>{
        private Node<E> current = head.next;

        public boolean hasNext(){
            return current != tail;
        }

        public E next(){
            if(!hasNext())
                throw new NoSuchElementException();
            E data = current.data;
            current = current.next;
            return data;
        }
    }

    private int modCount=0;

}
