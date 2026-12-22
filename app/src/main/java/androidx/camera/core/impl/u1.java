package androidx.camera.core.impl;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface u1 {
    public static final u1 EMPTY = new a();
    public static final List<Integer> QUALITY_HIGH_TO_LOW = DesugarCollections.unmodifiableList(Arrays.asList(13, 10, 8, 11, 6, 5, 4, 9, 3, 7, 2));

    public class a implements u1 {
        @Override // androidx.camera.core.impl.u1
        public w1 getAll(int i10) {
            return null;
        }

        @Override // androidx.camera.core.impl.u1
        public boolean hasProfile(int i10) {
            return false;
        }
    }

    w1 getAll(int i10);

    boolean hasProfile(int i10);
}
