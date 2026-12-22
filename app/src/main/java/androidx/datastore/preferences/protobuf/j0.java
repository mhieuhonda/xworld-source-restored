package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements i0 {
    public static y.i a(Object obj, long j10) {
        return (y.i) r1.H(obj, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void makeImmutableListAt(Object obj, long j10) {
        a(obj, j10).makeImmutable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.datastore.preferences.protobuf.y$i, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // androidx.datastore.preferences.protobuf.i0
    public <E> void mergeListsAt(Object obj, Object obj2, long j10) {
        y.i iVarA = a(obj, j10);
        ?? A = a(obj2, j10);
        int size = iVarA.size();
        int size2 = A.size();
        ?? r02 = iVarA;
        r02 = iVarA;
        if (size > 0 && size2 > 0) {
            boolean zIsModifiable = iVarA.isModifiable();
            ?? MutableCopyWithCapacity = iVarA;
            if (!zIsModifiable) {
                MutableCopyWithCapacity = iVarA.mutableCopyWithCapacity(size2 + size);
            }
            MutableCopyWithCapacity.addAll(A);
            r02 = MutableCopyWithCapacity;
        }
        if (size > 0) {
            A = r02;
        }
        r1.Y(obj, j10, A);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public <L> List<L> mutableListAt(Object obj, long j10) {
        y.i iVarA = a(obj, j10);
        if (iVarA.isModifiable()) {
            return iVarA;
        }
        int size = iVarA.size();
        y.i iVarMutableCopyWithCapacity = iVarA.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        r1.Y(obj, j10, iVarMutableCopyWithCapacity);
        return iVarMutableCopyWithCapacity;
    }
}
