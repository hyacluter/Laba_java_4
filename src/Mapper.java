import java.util.ArrayList;
import java.util.List;
class Mapper {
    public static <T, P> List<P> map(List<T> list, Function<T, P> func) {
        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(func.apply(item));
        }
        return result;
    }
}