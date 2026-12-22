package vj;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.d f47209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47210b;

    public d(@NotNull kotlin.reflect.d type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f47209a = type;
        this.f47210b = bk.a.getFullName(type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && d.class == obj.getClass() && Intrinsics.areEqual(getValue(), ((d) obj).getValue());
    }

    @NotNull
    public final kotlin.reflect.d getType() {
        return this.f47209a;
    }

    @Override // vj.a
    @NotNull
    public String getValue() {
        return this.f47210b;
    }

    public int hashCode() {
        return getValue().hashCode();
    }

    @NotNull
    public String toString() {
        return getValue();
    }
}
