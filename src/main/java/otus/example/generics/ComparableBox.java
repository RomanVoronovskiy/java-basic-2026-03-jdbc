package otus.example.generics;

public class ComparableBox implements Comparable<ComparableBox> {

    private int size;

    @Override
    public int compareTo(ComparableBox o) {
        return this.size - o.size;
    }
}
