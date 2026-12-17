public class Box<T> {
    private T item;
    public Box() {
        this.item = null;
    }
    public Box(T item) {
        this.item = item;
    }
    public T get() {
        T tmp = item;
        item= null;
        return tmp;
    }
    public void put(T item) {
        if (this.item != null) {
            throw new IllegalStateException("Коробка не пуста");
        }
        this.item =item;
    }
    public boolean isEmpty() {
        return item == null;
    }
    @Override
    public String toString() {
        return "Box{item=" + (item == null ? "пусто" : item) +"}";
    }
}