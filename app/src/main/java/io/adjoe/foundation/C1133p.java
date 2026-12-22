package io.adjoe.foundation;

import io.adjoe.johttp.Request;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1133p extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1133p f27063a = new C1133p();

    public C1133p() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Intrinsics.checkNotNullParameter((Request.PostBuilder) obj, "$this$null");
        return Unit.INSTANCE;
    }
}
