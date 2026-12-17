import java.util.List;
public class ReducerUtil {
    public static <T> T reduce(List<T> list, T identity, Reducer<T> reducer) {
        T acc = identity;
        for (T item : list) {
            acc = reducer.reduce(acc, item);
        }
        return acc;
    }
}