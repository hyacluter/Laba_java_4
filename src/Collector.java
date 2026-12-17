import java.util.List;
public class Collector {
    public static <T, P> P collect(List<T> source, Supplier<P> supplier, Accumulator<P, T> accumulator) {
        P result = supplier.get();
        for (T item : source) {
            accumulator.accept(result, item);
        }
        return result;
    }
}