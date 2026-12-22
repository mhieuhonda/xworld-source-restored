package io.adjoe.johttp;

import io.adjoe.utils.Time;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Time f27215a;

    public s(Time timeout) {
        Intrinsics.checkNotNullParameter(null, "interceptor");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f27215a = timeout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        sVar.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f27215a, sVar.f27215a);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "Async(interceptor=null, timeout=" + this.f27215a + ')';
    }
}
