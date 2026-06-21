import java.util.*;

public class BrowserArrayList<E> implements Iterable<E>{

    private static final int DEFAULT_CAPACITY = 10;

    private E[] array;
    private int front;
    private int size;

    public BrowserArrayList(){
        array = (E[]) new Object[DEFAULT_CAPACITY];
        front = 0;
        size=0;
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    private int capacity(){
        return array.length;
    }

    private int index(int i){
        int idx = (front+i)%capacity();
        return idx;
    }
    private void resize(int newCapacity){
        E[] newArray = (E[]) new Object[newCapacity];

        for(int i=0; i<size; i++)
            newArray[i] = array[index(i)];

        array = newArray;
        front =0;
    }

    public void enqueue(E element){
        if(size == capacity())
            resize(capacity()*2);
        array[index(size)]= element;
        size++;
    }

    public E dequeue(){
        if(isEmpty())
            throw new NoSuchElementException();

        E value = array[front];
        array[front] = null;
        front = (front+1)%capacity();
        size--;
        return value;
    }

    public void clear(){
        array = (E[]) new Object[DEFAULT_CAPACITY];
        front =0;
        size=0;
    }

    public Iterator<E> iterator(){
        return new ArrayListIterator();
    }

    private class ArrayListIterator implements Iterator<E>{
        private int current = 0;
        public boolean hasNext(){
            return current<size;
        }
        public E next(){
            if(!hasNext())
                throw new NoSuchElementException();
            return array[index(current++)];
        }
    }
}
