package androidx.compose.ui.platform;

import androidx.compose.ui.p;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d2 implements androidx.compose.ui.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.m1 f9975a = androidx.compose.runtime.z1.mutableFloatStateOf(1.0f);

    @Override // androidx.compose.ui.p, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R fold(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) p.a.fold(this, r10, function2);
    }

    @Override // androidx.compose.ui.p, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.b bVar) {
        return (E) p.a.get(this, bVar);
    }

    @Override // androidx.compose.ui.p, kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public /* bridge */ /* synthetic */ CoroutineContext.b getKey() {
        return androidx.compose.ui.o.a(this);
    }

    @Override // androidx.compose.ui.p
    public float getScaleFactor() {
        return this.f9975a.getFloatValue();
    }

    @Override // androidx.compose.ui.p, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.b bVar) {
        return p.a.minusKey(this, bVar);
    }

    @Override // androidx.compose.ui.p, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return p.a.plus(this, coroutineContext);
    }

    public void setScaleFactor(float f10) {
        this.f9975a.setFloatValue(f10);
    }
}
