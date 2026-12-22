package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements c {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.b f5611a = new androidx.compose.runtime.collection.b(new c.a[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.a f5613c;

    public final void a(int i10) {
        if (i10 < 0 || i10 >= getSize()) {
            throw new IndexOutOfBoundsException("Index " + i10 + ", size " + getSize());
        }
    }

    public final void addInterval(int i10, Object obj) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("size should be >=0, but was " + i10).toString());
        }
        if (i10 == 0) {
            return;
        }
        c.a aVar = new c.a(getSize(), i10, obj);
        this.f5612b = getSize() + i10;
        this.f5611a.add(aVar);
    }

    public final boolean b(c.a aVar, int i10) {
        return i10 < aVar.getStartIndex() + aVar.getSize() && aVar.getStartIndex() <= i10;
    }

    public final c.a c(int i10) {
        c.a aVar = this.f5613c;
        if (aVar != null && b(aVar, i10)) {
            return aVar;
        }
        androidx.compose.runtime.collection.b bVar = this.f5611a;
        c.a aVar2 = (c.a) bVar.getContent()[d.a(bVar, i10)];
        this.f5613c = aVar2;
        return aVar2;
    }

    @Override // androidx.compose.foundation.lazy.layout.c
    public void forEach(int i10, int i11, @NotNull Function1<? super c.a, Unit> function1) {
        a(i10);
        a(i11);
        if (i11 < i10) {
            throw new IllegalArgumentException(("toIndex (" + i11 + ") should be not smaller than fromIndex (" + i10 + ')').toString());
        }
        int iA = d.a(this.f5611a, i10);
        int startIndex = ((c.a) this.f5611a.getContent()[iA]).getStartIndex();
        while (startIndex <= i11) {
            c.a aVar = (c.a) this.f5611a.getContent()[iA];
            function1.invoke(aVar);
            startIndex += aVar.getSize();
            iA++;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.c
    @NotNull
    public c.a get(int i10) {
        a(i10);
        return c(i10);
    }

    @Override // androidx.compose.foundation.lazy.layout.c
    public int getSize() {
        return this.f5612b;
    }
}
