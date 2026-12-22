package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.c;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f5920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c.b f5921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c.InterfaceC0137c f5922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LayoutDirection f5923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f5927l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5928m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5929n;

    public /* synthetic */ c(int i10, int i11, List list, long j10, Object obj, Orientation orientation, c.b bVar, c.InterfaceC0137c interfaceC0137c, LayoutDirection layoutDirection, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, list, j10, obj, orientation, bVar, interfaceC0137c, layoutDirection, z10);
    }

    public final int a(h1 h1Var) {
        return this.f5925j ? h1Var.getHeight() : h1Var.getWidth();
    }

    public final void applyScrollDelta(int i10) {
        this.f5928m = getOffset() + i10;
        int length = this.f5927l.length;
        for (int i11 = 0; i11 < length; i11++) {
            boolean z10 = this.f5925j;
            if ((z10 && i11 % 2 == 1) || (!z10 && i11 % 2 == 0)) {
                int[] iArr = this.f5927l;
                iArr[i11] = iArr[i11] + i10;
            }
        }
    }

    public final long b(int i10) {
        int[] iArr = this.f5927l;
        int i11 = i10 * 2;
        return o4.r.IntOffset(iArr[i11], iArr[i11 + 1]);
    }

    public final int getCrossAxisSize() {
        return this.f5926k;
    }

    @Override // androidx.compose.foundation.pager.d
    public int getIndex() {
        return this.f5916a;
    }

    @NotNull
    public final Object getKey() {
        return this.f5920e;
    }

    @Override // androidx.compose.foundation.pager.d
    public int getOffset() {
        return this.f5928m;
    }

    public final int getSize() {
        return this.f5917b;
    }

    public final void place(@NotNull h1.a aVar) {
        h1.a aVar2;
        int iM5720getXimpl;
        int iM5721getYimpl;
        if (this.f5929n == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int size = this.f5918c.size();
        int i10 = 0;
        while (i10 < size) {
            h1 h1Var = (h1) this.f5918c.get(i10);
            long jB = b(i10);
            if (this.f5924i) {
                if (this.f5925j) {
                    iM5720getXimpl = o4.q.m5720getXimpl(jB);
                } else {
                    iM5720getXimpl = (this.f5929n - o4.q.m5720getXimpl(jB)) - a(h1Var);
                }
                if (this.f5925j) {
                    iM5721getYimpl = (this.f5929n - o4.q.m5721getYimpl(jB)) - a(h1Var);
                } else {
                    iM5721getYimpl = o4.q.m5721getYimpl(jB);
                }
                jB = o4.r.IntOffset(iM5720getXimpl, iM5721getYimpl);
            }
            long j10 = this.f5919d;
            long jIntOffset = o4.r.IntOffset(o4.q.m5720getXimpl(jB) + o4.q.m5720getXimpl(j10), o4.q.m5721getYimpl(jB) + o4.q.m5721getYimpl(j10));
            if (this.f5925j) {
                aVar2 = aVar;
                h1.a.m3013placeWithLayeraW9wM$default(aVar2, h1Var, jIntOffset, 0.0f, null, 6, null);
            } else {
                aVar2 = aVar;
                h1.a.m3012placeRelativeWithLayeraW9wM$default(aVar2, h1Var, jIntOffset, 0.0f, null, 6, null);
            }
            i10++;
            aVar = aVar2;
        }
    }

    public final void position(int i10, int i11, int i12) {
        int width;
        this.f5928m = i10;
        this.f5929n = this.f5925j ? i12 : i11;
        List list = this.f5918c;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            h1 h1Var = (h1) list.get(i13);
            int i14 = i13 * 2;
            if (this.f5925j) {
                int[] iArr = this.f5927l;
                c.b bVar = this.f5921f;
                if (bVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment");
                }
                iArr[i14] = bVar.align(h1Var.getWidth(), i11, this.f5923h);
                this.f5927l[i14 + 1] = i10;
                width = h1Var.getHeight();
            } else {
                int[] iArr2 = this.f5927l;
                iArr2[i14] = i10;
                int i15 = i14 + 1;
                c.InterfaceC0137c interfaceC0137c = this.f5922g;
                if (interfaceC0137c == null) {
                    throw new IllegalArgumentException("null verticalAlignment");
                }
                iArr2[i15] = interfaceC0137c.align(h1Var.getHeight(), i12);
                width = h1Var.getWidth();
            }
            i10 += width;
        }
    }

    public c(int i10, int i11, List list, long j10, Object obj, Orientation orientation, c.b bVar, c.InterfaceC0137c interfaceC0137c, LayoutDirection layoutDirection, boolean z10) {
        this.f5916a = i10;
        this.f5917b = i11;
        this.f5918c = list;
        this.f5919d = j10;
        this.f5920e = obj;
        this.f5921f = bVar;
        this.f5922g = interfaceC0137c;
        this.f5923h = layoutDirection;
        this.f5924i = z10;
        this.f5925j = orientation == Orientation.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i12 = 0; i12 < size; i12++) {
            h1 h1Var = (h1) list.get(i12);
            iMax = Math.max(iMax, !this.f5925j ? h1Var.getHeight() : h1Var.getWidth());
        }
        this.f5926k = iMax;
        this.f5927l = new int[this.f5918c.size() * 2];
        this.f5929n = Integer.MIN_VALUE;
    }
}
