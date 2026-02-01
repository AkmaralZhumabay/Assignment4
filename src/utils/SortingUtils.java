package utils;

import java.util.Comparator;
import java.util.List;

public class SortingUtils {
    // generic utility with lambda comparator
    public static <T> void sortBy(List<T> list, Comparator<T> comparator) {
        list.sort(comparator);
    }
}