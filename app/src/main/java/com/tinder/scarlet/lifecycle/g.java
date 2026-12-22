package com.tinder.scarlet.lifecycle;

import fa.c;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import nb.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return h.compareValues(Long.valueOf(((Timed) obj).time()), Long.valueOf(((Timed) obj2).time()));
        }
    }

    public static final boolean a(c.a aVar) {
        return aVar instanceof c.a.AbstractC0369c;
    }

    public static final boolean b(c.a aVar) {
        return Intrinsics.areEqual(aVar, c.a.AbstractC0369c.C0370a.INSTANCE);
    }

    @NotNull
    public static final c.a combine(@NotNull List<Timed<c.a>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Timed<c.a>> list2 = list;
        boolean z10 = list2 instanceof Collection;
        if (!z10 || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                Object objValue = ((Timed) it.next()).value();
                Intrinsics.checkNotNullExpressionValue(objValue, "it.value()");
                if (b((c.a) objValue)) {
                    return c.a.AbstractC0369c.C0370a.INSTANCE;
                }
            }
        }
        if (!z10 || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                Object objValue2 = ((Timed) it2.next()).value();
                Intrinsics.checkNotNullExpressionValue(objValue2, "it.value()");
                if (a((c.a) objValue2)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        Object objValue3 = ((Timed) obj).value();
                        Intrinsics.checkNotNullExpressionValue(objValue3, "it.value()");
                        if (a((c.a) objValue3)) {
                            arrayList.add(obj);
                        }
                    }
                    Object objValue4 = ((Timed) p0.first(p0.sortedWith(arrayList, new a()))).value();
                    Intrinsics.checkNotNullExpressionValue(objValue4, "filter { it.value().isSt…st()\n            .value()");
                    return (c.a) objValue4;
                }
            }
        }
        return c.a.b.INSTANCE;
    }

    public static final boolean isEquivalentTo(@NotNull c.a aVar, @NotNull c.a other) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (Intrinsics.areEqual(aVar, other)) {
            return true;
        }
        return a(aVar) && a(other);
    }
}
