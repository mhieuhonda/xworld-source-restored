package cd;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f16676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f16677b;

    public static final class a implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.reflect.d f16679b;

        public a(kotlin.reflect.d dVar) {
            this.f16679b = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new m(t.this.getCompute().invoke(this.f16679b));
        }
    }

    public t(@NotNull Function1<? super kotlin.reflect.d, ? extends yc.b> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f16676a = compute;
        this.f16677b = new v();
    }

    @Override // cd.s2
    public yc.b get(@NotNull kotlin.reflect.d key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.f16677b.get(tb.a.getJavaClass(key));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        l1 l1Var = (l1) obj;
        Object orSetWithLock = l1Var.reference.get();
        if (orSetWithLock == null) {
            orSetWithLock = l1Var.getOrSetWithLock(new a(key));
        }
        return ((m) orSetWithLock).serializer;
    }

    @NotNull
    public final Function1<kotlin.reflect.d, yc.b> getCompute() {
        return this.f16676a;
    }

    @Override // cd.s2
    public boolean isStored(@NotNull kotlin.reflect.d key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f16677b.isStored(tb.a.getJavaClass(key));
    }
}
