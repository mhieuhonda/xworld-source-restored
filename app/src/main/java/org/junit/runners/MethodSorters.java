package org.junit.runners;

import java.lang.reflect.Method;
import java.util.Comparator;
import ti.f;

/* JADX INFO: loaded from: classes7.dex */
public enum MethodSorters {
    NAME_ASCENDING(f.NAME_ASCENDING),
    JVM(null),
    DEFAULT(f.DEFAULT);

    private final Comparator<Method> comparator;

    MethodSorters(Comparator comparator) {
        this.comparator = comparator;
    }

    public Comparator<Method> getComparator() {
        return this.comparator;
    }
}
