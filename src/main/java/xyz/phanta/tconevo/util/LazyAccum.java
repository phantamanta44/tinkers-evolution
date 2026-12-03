package xyz.phanta.tconevo.util;

import java.util.ArrayList;
import java.util.List;

// this interface is not very useful; it's just a historical artifact of the original libnine-based design
@FunctionalInterface
public interface LazyAccum<T> {

    void accumulate(List<T> collector);

    default void collectTo(List<T> list) {
        accumulate(list);
    }

    default List<T> collect() {
        List<T> list = new ArrayList<>();
        collectTo(list);
        return list;
    }

}
