package vj;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47208a;

    public c(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f47208a = value;
    }

    public static /* synthetic */ c copy$default(c cVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.f47208a;
        }
        return cVar.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f47208a;
    }

    @NotNull
    public final c copy(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new c(value);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.areEqual(this.f47208a, ((c) obj).f47208a);
    }

    @Override // vj.a
    @NotNull
    public String getValue() {
        return this.f47208a;
    }

    public int hashCode() {
        return this.f47208a.hashCode();
    }

    @NotNull
    public String toString() {
        return getValue();
    }
}
