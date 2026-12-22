package yb;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yb.l;

/* JADX INFO: loaded from: classes6.dex */
public class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f47874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparable f47875b;

    public f(@NotNull Comparable<Object> start, @NotNull Comparable<Object> endExclusive) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(endExclusive, "endExclusive");
        this.f47874a = start;
        this.f47875b = endExclusive;
    }

    @Override // yb.l
    public /* bridge */ boolean contains(@NotNull Comparable<Object> comparable) {
        return l.a.contains(this, comparable);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (isEmpty() && ((f) obj).isEmpty()) {
            return true;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(getStart(), fVar.getStart()) && Intrinsics.areEqual(getEndExclusive(), fVar.getEndExclusive());
    }

    @Override // yb.l
    @NotNull
    public Comparable<Object> getEndExclusive() {
        return this.f47875b;
    }

    @Override // yb.l
    @NotNull
    public Comparable<Object> getStart() {
        return this.f47874a;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getStart().hashCode() * 31) + getEndExclusive().hashCode();
    }

    @Override // yb.l
    public /* bridge */ boolean isEmpty() {
        return l.a.isEmpty(this);
    }

    @NotNull
    public String toString() {
        return getStart() + "..<" + getEndExclusive();
    }
}
