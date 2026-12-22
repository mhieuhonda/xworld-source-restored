package io.adjoe.johttp;

import io.adjoe.johttp.HttpError;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends Lambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f27217a = new v();

    public v() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int code;
        ((Number) obj).intValue();
        HttpError e10 = (HttpError) obj2;
        Intrinsics.checkNotNullParameter(e10, "e");
        boolean z10 = true;
        if (!(e10 instanceof HttpError.Timeout ? true : e10 instanceof HttpError.Network ? true : e10 instanceof HttpError.Unknown) && (!(e10 instanceof HttpError.Http) || 500 > (code = ((HttpError.Http) e10).getCode()) || code >= 600)) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
