package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class q1 {
    public static final int sumOfUByte(@NotNull Iterable<kotlin.n> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<kotlin.n> it = iterable.iterator();
        int iM4972constructorimpl = 0;
        while (it.hasNext()) {
            iM4972constructorimpl = kotlin.p.m4972constructorimpl(iM4972constructorimpl + kotlin.p.m4972constructorimpl(it.next().getData() & 255));
        }
        return iM4972constructorimpl;
    }

    public static final int sumOfUInt(@NotNull Iterable<kotlin.p> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<kotlin.p> it = iterable.iterator();
        int iM4972constructorimpl = 0;
        while (it.hasNext()) {
            iM4972constructorimpl = kotlin.p.m4972constructorimpl(iM4972constructorimpl + it.next().getData());
        }
        return iM4972constructorimpl;
    }

    public static long sumOfULong(@NotNull Iterable<kotlin.r> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<kotlin.r> it = iterable.iterator();
        long jM4997constructorimpl = 0;
        while (it.hasNext()) {
            jM4997constructorimpl = kotlin.r.m4997constructorimpl(jM4997constructorimpl + it.next().getData());
        }
        return jM4997constructorimpl;
    }

    public static final int sumOfUShort(@NotNull Iterable<kotlin.u> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<kotlin.u> it = iterable.iterator();
        int iM4972constructorimpl = 0;
        while (it.hasNext()) {
            iM4972constructorimpl = kotlin.p.m4972constructorimpl(iM4972constructorimpl + kotlin.p.m4972constructorimpl(it.next().getData() & kotlin.u.MAX_VALUE));
        }
        return iM4972constructorimpl;
    }

    @NotNull
    public static byte[] toUByteArray(@NotNull Collection<kotlin.n> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        byte[] bArrM4954constructorimpl = kotlin.o.m4954constructorimpl(collection.size());
        Iterator<kotlin.n> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            kotlin.o.m4965setVurrAj0(bArrM4954constructorimpl, i10, it.next().getData());
            i10++;
        }
        return bArrM4954constructorimpl;
    }

    @NotNull
    public static int[] toUIntArray(@NotNull Collection<kotlin.p> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        int[] iArrM4979constructorimpl = kotlin.q.m4979constructorimpl(collection.size());
        Iterator<kotlin.p> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            kotlin.q.m4990setVXSXFK8(iArrM4979constructorimpl, i10, it.next().getData());
            i10++;
        }
        return iArrM4979constructorimpl;
    }

    @NotNull
    public static long[] toULongArray(@NotNull Collection<kotlin.r> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        long[] jArrM5019constructorimpl = kotlin.s.m5019constructorimpl(collection.size());
        Iterator<kotlin.r> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            kotlin.s.m5030setk8EXiF4(jArrM5019constructorimpl, i10, it.next().getData());
            i10++;
        }
        return jArrM5019constructorimpl;
    }

    @NotNull
    public static final short[] toUShortArray(@NotNull Collection<kotlin.u> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        short[] sArrM5174constructorimpl = kotlin.v.m5174constructorimpl(collection.size());
        Iterator<kotlin.u> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            kotlin.v.m5185set01HTLdE(sArrM5174constructorimpl, i10, it.next().getData());
            i10++;
        }
        return sArrM5174constructorimpl;
    }
}
