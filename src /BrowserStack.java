import java.util.*;

public class BrowserStack<E> implements Iterable<E> {

    private BrowserLinkedList<E> list;

    public BrowserStack(){
        list = new BrowserLinkedList<>();
    }

    public int size(){
        return list.size();
    }

    public void push(E element){
        list.addFirst(element);
    }

    public E pop(){
        if (isEmpty())
            throw new EmptyStackException();
        return list.removeFirst();
    }

    public E peek(){
        if(isEmpty())
            throw new EmptyStackException();
        return list.getFirst();
    }

    public boolean isEmpty(){
        return list.size()==0;
    }

    public void clear(){
        list.clear();
    }

    public Iterator<E> iterator(){
        return list.iterator();
    }
}
