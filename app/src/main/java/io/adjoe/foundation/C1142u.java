package io.adjoe.foundation;

import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.utils.joshi.AnyNumberPreservingFactory;
import io.adjoe.utils.joshi.RawJsonAdapterFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1142u extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1142u f27098a = new C1142u();

    public C1142u() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Joshi.Builder enhanceJoshi = (Joshi.Builder) obj;
        Intrinsics.checkNotNullParameter(enhanceJoshi, "$this$enhanceJoshi");
        enhanceJoshi.add((JsonAdapter.Factory) new AnyNumberPreservingFactory());
        enhanceJoshi.add((JsonAdapter.Factory) new RawJsonAdapterFactory());
        return Unit.INSTANCE;
    }
}
