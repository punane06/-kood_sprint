package sprint;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class CustomIterator implements Iterator<Integer> {

    private final List<Integer> data;
    private int currentIndex = 0; 

    public CustomIterator(List<Integer> list) {
        this.data = list;
    }

    @Override
    public boolean hasNext() {
        return currentIndex < data.size();
    }

    @Override
    public Integer next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Cannot call next() because the iterator has reached the end of the list.");
        }
        
        Integer element = data.get(currentIndex);
        currentIndex++;
        return element;
    }
}