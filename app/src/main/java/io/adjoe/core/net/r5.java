package io.adjoe.core.net;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q5 f26523a;

    public r5(q5 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f26523a = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r5) && this.f26523a == ((r5) obj).f26523a;
    }

    public final int hashCode() {
        return this.f26523a.hashCode();
    }

    public final String toString() {
        return "ExtraPayload(source=" + this.f26523a + ')';
    }
}
