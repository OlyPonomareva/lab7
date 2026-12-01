public class LZ71 {
    static class MyBox<T extends Comparable<T>> implements Comparable<MyBox<T>> {
        private T value;

        public void add(T item) { value = item; }
        public T get() { return value; }
        public boolean isEmpty() { return value == null; }

        public int compareTo(MyBox<T> box) {
            if (isEmpty() || box.isEmpty()) throw new IllegalStateException("Коробка пустая");
            return value.compareTo(box.value);
        }
    }

    public static <T> void printArray(T[] items) {
        for (int i = 0; i < items.length; i++) System.out.println(items[i]);
    }

    public static <T extends Comparable<T>> T findMax(MyBox<T> a, MyBox<T> b) {
        return a.compareTo(b) < 0 ? b.get() : a.get();
    }

    public static void main(String[] args) {
        MyBox<Integer> a = new MyBox<>();
        MyBox<Integer> b = new MyBox<>();
        System.out.println("Пустая: " + a.isEmpty());
        a.add(18);
        b.add(7);
        MyBox<String> word = new MyBox<>();
        word.add("Hello");
        MyBox<Double> number = new MyBox<>();
        number.add(4.25);
        System.out.println(a.get() + ", " + word.get() + ", " + number.get());
        System.out.println("Пустая: " + a.isEmpty());
        printArray(new String[]{"one", "two"});
        printArray(new Integer[]{4, 8, 12});
        printArray(new Double[]{0.5, 1.5});
        System.out.println("Большее: " + findMax(a, b));
    }
}
