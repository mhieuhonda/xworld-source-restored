package kotlin.reflect.full;

import kotlin.reflect.d;
import kotlin.reflect.jvm.internal.impl.utils.b;
import kotlin.reflect.o;

/* JADX INFO: loaded from: classes6.dex */
public class b implements b.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f30507a;

    public b(o oVar) {
        this.f30507a = oVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.utils.b.d
    public Iterable getNeighbors(Object obj) {
        return KClasses.f(this.f30507a, (d) obj);
    }
}
