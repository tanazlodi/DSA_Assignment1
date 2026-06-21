import java.util.*;

public class StackIterator<E> implements Iterator<E> {

    private final Iterator<E> it;

    public StackIterator(BrowserStack<E> stack) {
        this.it = stack.iterator();
    }

    @Override
    public boolean hasNext() {
        return it.hasNext();
    }

    @Override
    public E next() {
        return it.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
