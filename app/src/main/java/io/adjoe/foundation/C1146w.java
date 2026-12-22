package io.adjoe.foundation;

import io.adjoe.johttp.Request;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1146w extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1146w f27111a = new C1146w();

    public C1146w() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Intrinsics.checkNotNullParameter((Request.PostBuilder) obj, "$this$null");
        return Unit.INSTANCE;
    }
}
