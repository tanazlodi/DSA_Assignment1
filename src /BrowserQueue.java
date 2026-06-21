import java.util.*;

public class BrowserQueue<E> implements Iterable<E>{
    private BrowserArrayList<E> list;

    public BrowserQueue(){
        list = new BrowserArrayList<>();
    }

    public void enqueue(E element){
        list.enqueue(element);
    }

    public E dequeue(){
        return list.dequeue();
    }

    public boolean isEmpty(){
        return list.isEmpty();
    }

    public void clear(){
        list.clear();
    }

    public Iterator<E> iterator(){
        return list.iterator();
    }
}
