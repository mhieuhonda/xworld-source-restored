package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 extends h0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10610a;

    public j0(@NotNull String str) {
        super(null);
        this.f10610a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j0) && Intrinsics.areEqual(this.f10610a, ((j0) obj).f10610a);
    }

    @NotNull
    public final String getVerbatim() {
        return this.f10610a;
    }

    public int hashCode() {
        return this.f10610a.hashCode();
    }

    @NotNull
    public String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.f10610a + ')';
    }
}
