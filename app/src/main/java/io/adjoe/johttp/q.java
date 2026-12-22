package io.adjoe.johttp;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends AbstractC1154r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RequestInterceptor f27214a;

    public q(RequestInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.f27214a = interceptor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.areEqual(this.f27214a, ((q) obj).f27214a);
    }

    public final int hashCode() {
        return this.f27214a.hashCode();
    }

    public final String toString() {
        return "Sync(interceptor=" + this.f27214a + ')';
    }
}
