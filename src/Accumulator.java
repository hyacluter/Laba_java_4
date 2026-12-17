public interface Accumulator<P, T> {
    void accept(P collection, T value);
}
