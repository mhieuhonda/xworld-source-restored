package kotlin.collections;

import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 extends d implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f30305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30307c;

    public f1(@NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f30305a = list;
    }

    @Override // kotlin.collections.d, java.util.List
    public Object get(int i10) {
        d.INSTANCE.checkElementIndex$kotlin_stdlib(i10, this.f30307c);
        return this.f30305a.get(this.f30306b + i10);
    }

    @Override // kotlin.collections.d, kotlin.collections.b
    public int getSize() {
        return this.f30307c;
    }

    public final void move(int i10, int i11) {
        d.INSTANCE.checkRangeIndexes$kotlin_stdlib(i10, i11, this.f30305a.size());
        this.f30306b = i10;
        this.f30307c = i11 - i10;
    }
}
