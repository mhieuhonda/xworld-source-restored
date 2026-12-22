package yb;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yb.e;

/* JADX INFO: loaded from: classes6.dex */
public class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f47876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparable f47877b;

    public g(@NotNull Comparable<Object> start, @NotNull Comparable<Object> endInclusive) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(endInclusive, "endInclusive");
        this.f47876a = start;
        this.f47877b = endInclusive;
    }

    @Override // yb.e
    public /* bridge */ boolean contains(@NotNull Comparable<Object> comparable) {
        return e.a.contains(this, comparable);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        if (isEmpty() && ((g) obj).isEmpty()) {
            return true;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(getStart(), gVar.getStart()) && Intrinsics.areEqual(getEndInclusive(), gVar.getEndInclusive());
    }

    @Override // yb.e
    @NotNull
    public Comparable<Object> getEndInclusive() {
        return this.f47877b;
    }

    @Override // yb.e
    @NotNull
    public Comparable<Object> getStart() {
        return this.f47876a;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getStart().hashCode() * 31) + getEndInclusive().hashCode();
    }

    @Override // yb.e
    public /* bridge */ boolean isEmpty() {
        return e.a.isEmpty(this);
    }

    @NotNull
    public String toString() {
        return getStart() + ".." + getEndInclusive();
    }
}
