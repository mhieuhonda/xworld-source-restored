package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f32333a;

    public e(@NotNull c arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "arrayMap");
        this.f32333a = arrayMap;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.a
    @NotNull
    public final c getArrayMap() {
        return this.f32333a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.a
    public final void registerComponent(@NotNull kotlin.reflect.d tClass, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        Intrinsics.checkNotNullParameter(value, "value");
        int id2 = getTypeRegistry().getId(tClass);
        int size = this.f32333a.getSize();
        if (size == 0) {
            this.f32333a = new n(value, id2);
            return;
        }
        if (size == 1) {
            c cVar = this.f32333a;
            Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
            n nVar = (n) cVar;
            if (nVar.getIndex() == id2) {
                this.f32333a = new n(value, id2);
                return;
            } else {
                d dVar = new d();
                this.f32333a = dVar;
                dVar.set(nVar.getIndex(), nVar.getValue());
            }
        }
        this.f32333a.set(id2, value);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e() {
        h hVar = h.INSTANCE;
        Intrinsics.checkNotNull(hVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(hVar);
    }
}
