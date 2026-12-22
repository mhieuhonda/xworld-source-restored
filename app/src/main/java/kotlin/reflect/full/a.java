package kotlin.reflect.full;

import kotlin.reflect.jvm.internal.impl.utils.b;
import kotlin.reflect.q;

/* JADX INFO: loaded from: classes6.dex */
public class a implements b.d {
    public static final a INSTANCE = new a();

    @Override // kotlin.reflect.jvm.internal.impl.utils.b.d
    public Iterable getNeighbors(Object obj) {
        return KClasses.a((q) obj);
    }
}
