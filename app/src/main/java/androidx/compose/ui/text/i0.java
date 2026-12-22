package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10486a;

    public i0(@NotNull String str) {
        this.f10486a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i0) && Intrinsics.areEqual(this.f10486a, ((i0) obj).f10486a);
    }

    @NotNull
    public final String getUrl() {
        return this.f10486a;
    }

    public int hashCode() {
        return this.f10486a.hashCode();
    }

    @NotNull
    public String toString() {
        return "UrlAnnotation(url=" + this.f10486a + ')';
    }
}
