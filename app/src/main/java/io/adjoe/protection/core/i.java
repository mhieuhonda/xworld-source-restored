package io.adjoe.protection.core;

import androidx.annotation.NonNull;
import j$.util.Map;
import j$.util.function.BiFunction$CC;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes6.dex */
public final class i {
    @SafeVarargs
    public static Collection<? extends x> a(@NonNull Iterator<? extends x>... itArr) {
        HashMap map = new HashMap();
        for (Iterator<? extends x> it : itArr) {
            while (it.hasNext()) {
                x next = it.next();
                Map.EL.merge(map, next.f27490a.trim().toLowerCase(), next, new BiFunction() { // from class: io.adjoe.protection.core.c0
                    public /* synthetic */ BiFunction andThen(Function function) {
                        return BiFunction$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        return i.a((x) obj, (x) obj2);
                    }
                });
            }
        }
        return map.values();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static x a(x xVar, x xVar2) {
        return xVar.f27491b >= xVar2.f27491b ? xVar : xVar2;
    }
}
