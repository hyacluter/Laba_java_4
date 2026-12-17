public interface Reducer<T> {
    T reduce(T acc, T item);
}