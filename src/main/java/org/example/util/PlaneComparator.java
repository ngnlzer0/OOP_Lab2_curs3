package org.example.util;

import org.example.model.Plane;
import java.util.Comparator;

public class PlaneComparator implements Comparator<Plane> {

    @Override
    public int compare(Plane p1, Plane p2) {
        // 1. Спочатку порівнюємо за типом (ENUM має свій порядок оголошення)
        int typeCompare = p1.getChars().getType().compareTo(p2.getChars().getType());

        if (typeCompare != 0) {
            return typeCompare;
        }

        // 2. Якщо типи однакові, порівнюємо за ціною (Long)
        return Long.compare(p1.getPrice(), p2.getPrice());
    }
}
