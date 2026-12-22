package io.adjoe.core.net;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26641a;

    public v4(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f26641a = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v4) && Intrinsics.areEqual(this.f26641a, ((v4) obj).f26641a);
    }

    public final int hashCode() {
        return this.f26641a.hashCode();
    }

    public final String toString() {
        return "ErrorResponse(error=" + this.f26641a + ')';
    }
}
