package io.adjoe.johttp;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ResponseInterceptor f27216a;

    public t(ResponseInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.f27216a = interceptor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.areEqual(this.f27216a, ((t) obj).f27216a);
    }

    public final int hashCode() {
        return this.f27216a.hashCode();
    }

    public final String toString() {
        return "Sync(interceptor=" + this.f27216a + ')';
    }
}
