package io.adjoe.core.net;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26520a;

    public r1(String targetAppPackageName) {
        Intrinsics.checkNotNullParameter(targetAppPackageName, "targetAppPackageName");
        this.f26520a = targetAppPackageName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r1) && Intrinsics.areEqual(this.f26520a, ((r1) obj).f26520a);
    }

    public final int hashCode() {
        return this.f26520a.hashCode();
    }

    public final String toString() {
        return "ClickInfo(targetAppPackageName=" + this.f26520a + ')';
    }
}
