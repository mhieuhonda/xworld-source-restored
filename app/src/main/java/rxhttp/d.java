package rxhttp;

import kotlin.coroutines.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements rxhttp.wrapper.coroutines.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f45350a;

    public d(@NotNull Function1<? super e<Object>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f45350a = block;
    }

    @Override // rxhttp.wrapper.coroutines.a
    public Object await(@NotNull e<Object> eVar) {
        return this.f45350a.invoke(eVar);
    }
}
