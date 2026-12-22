package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.p;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n implements androidx.compose.ui.p {

    @NotNull
    public static final n INSTANCE = new n();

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
        return 1.0f;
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
}
