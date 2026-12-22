import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class MySet<E> implements Set<E> {
    private final HashMap<E, Object> hashMap = new HashMap<>();
    private final Object obj = new Object();


    @Override
    public int size() {
        return hashMap.size();
    }

    @Override
    public boolean isEmpty() {
        return hashMap.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return hashMap.containsKey(o);
    }

    @Override
    public Iterator<E> iterator() {
        return hashMap.keySet().iterator();
    }

    //lab08
    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return null;
    }

    @Override
    public int hashCode(){
        int hash = 0;
        for (E eachKey : hashMap.keySet()){
            if (eachKey != null){
                hash = 31 * hash + eachKey.hashCode();
            }
        }
        return hash;
    }

    @Override
    public boolean add(E e) {
        return hashMap.put(e,obj) == null;
    }

    @Override
    public boolean remove(Object o) {
        return hashMap.remove(o) == obj;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        return hashMap.keySet().containsAll(c);
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean isAdd = false;
        for (E eachOfC : c) {
            if (add(eachOfC)) {
                isAdd = true;
            }
        }
        return isAdd;
    }

    /**
     * retainAll mean Intersection.
     * */
    @Override
    public boolean retainAll(Collection<?> c) {
        return hashMap.keySet().retainAll(c);
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        return hashMap.keySet().removeAll(c);
    }

    @Override
    public void clear() {
        hashMap.clear();
    }

    @Override
    public String toString() {
        return hashMap.keySet().toString();
    }


}
