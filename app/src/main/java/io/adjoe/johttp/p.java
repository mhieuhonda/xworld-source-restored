package io.adjoe.johttp;

import io.adjoe.utils.Time;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends AbstractC1154r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Time f27213a;

    public p(Time timeout) {
        Intrinsics.checkNotNullParameter(null, "interceptor");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f27213a = timeout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        pVar.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f27213a, pVar.f27213a);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "Async(interceptor=null, timeout=" + this.f27213a + ')';
    }
}
