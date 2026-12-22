package io.adjoe.foundation;

import io.adjoe.johttp.Request;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1123k extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1123k f27038a = new C1123k();

    public C1123k() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Intrinsics.checkNotNullParameter((Request.PostBuilder) obj, "$this$null");
        return Unit.INSTANCE;
    }
}
