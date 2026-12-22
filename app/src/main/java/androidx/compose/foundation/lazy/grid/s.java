package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s implements h {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LayoutDirection f5510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f5513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f5514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f5515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f5516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5517m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5518n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5519o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5520p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5521q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f5522r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f5523s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5524t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5525u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5526v;

    public /* synthetic */ s(int i10, Object obj, boolean z10, int i11, int i12, boolean z11, LayoutDirection layoutDirection, int i13, int i14, List list, long j10, Object obj2, i iVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, obj, z10, i11, i12, z11, layoutDirection, i13, i14, list, j10, obj2, iVar);
    }

    public static /* synthetic */ void position$default(s sVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Object obj) {
        if ((i16 & 16) != 0) {
            i14 = -1;
        }
        if ((i16 & 32) != 0) {
            i15 = -1;
        }
        sVar.position(i10, i11, i12, i13, i14, i15);
    }

    public final int a(long j10) {
        return this.f5507c ? o4.q.m5721getYimpl(j10) : o4.q.m5720getXimpl(j10);
    }

    public final void applyScrollDelta(int i10) {
        if (this.f5526v) {
            return;
        }
        long jMo707getOffsetnOccac = mo707getOffsetnOccac();
        int iM5720getXimpl = this.f5507c ? o4.q.m5720getXimpl(jMo707getOffsetnOccac) : o4.q.m5720getXimpl(jMo707getOffsetnOccac) + i10;
        boolean z10 = this.f5507c;
        int iM5721getYimpl = o4.q.m5721getYimpl(jMo707getOffsetnOccac);
        if (z10) {
            iM5721getYimpl += i10;
        }
        this.f5523s = o4.r.IntOffset(iM5720getXimpl, iM5721getYimpl);
        int placeablesCount = getPlaceablesCount();
        for (int i11 = 0; i11 < placeablesCount; i11++) {
            LazyLayoutAnimation animation = this.f5516l.getAnimation(getKey(), i11);
            if (animation != null) {
                long jM718getRawOffsetnOccac = animation.m718getRawOffsetnOccac();
                int iM5720getXimpl2 = this.f5507c ? o4.q.m5720getXimpl(jM718getRawOffsetnOccac) : Integer.valueOf(o4.q.m5720getXimpl(jM718getRawOffsetnOccac) + i10).intValue();
                boolean z11 = this.f5507c;
                int iM5721getYimpl2 = o4.q.m5721getYimpl(jM718getRawOffsetnOccac);
                if (z11) {
                    iM5721getYimpl2 += i10;
                }
                animation.m720setRawOffsetgyyYBs(o4.r.IntOffset(iM5720getXimpl2, iM5721getYimpl2));
            }
        }
    }

    public final int b(h1 h1Var) {
        return this.f5507c ? h1Var.getHeight() : h1Var.getWidth();
    }

    @Override // androidx.compose.foundation.lazy.grid.h
    public int getColumn() {
        return this.f5525u;
    }

    @Override // androidx.compose.foundation.lazy.grid.h
    public Object getContentType() {
        return this.f5515k;
    }

    public final int getCrossAxisOffset() {
        return this.f5507c ? o4.q.m5720getXimpl(mo707getOffsetnOccac()) : o4.q.m5721getYimpl(mo707getOffsetnOccac());
    }

    public final int getCrossAxisSize() {
        return this.f5508d;
    }

    @Override // androidx.compose.foundation.lazy.grid.h
    public int getIndex() {
        return this.f5505a;
    }

    @Override // androidx.compose.foundation.lazy.grid.h
    @NotNull
    public Object getKey() {
        return this.f5506b;
    }

    public final int getMainAxisSize() {
        return this.f5517m;
    }

    public final int getMainAxisSizeWithSpacings() {
        return this.f5518n;
    }

    public final boolean getNonScrollableItem() {
        return this.f5526v;
    }

    @Override // androidx.compose.foundation.lazy.grid.h
    /* JADX INFO: renamed from: getOffset-nOcc-ac */
    public long mo707getOffsetnOccac() {
        return this.f5523s;
    }

    public final Object getParentData(int i10) {
        return ((h1) this.f5513i.get(i10)).getParentData();
    }

    public final int getPlaceablesCount() {
        return this.f5513i.size();
    }

    @Override // androidx.compose.foundation.lazy.grid.h
    public int getRow() {
        return this.f5524t;
    }

    @Override // androidx.compose.foundation.lazy.grid.h
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public long mo708getSizeYbymL2g() {
        return this.f5522r;
    }

    public final boolean isVertical() {
        return this.f5507c;
    }

    public final void place(@NotNull h1.a aVar) {
        h1.a aVar2;
        int iM5720getXimpl;
        int iM5721getYimpl;
        if (this.f5519o == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int placeablesCount = getPlaceablesCount();
        int i10 = 0;
        while (i10 < placeablesCount) {
            h1 h1Var = (h1) this.f5513i.get(i10);
            int iB = this.f5520p - b(h1Var);
            int i11 = this.f5521q;
            long jMo707getOffsetnOccac = mo707getOffsetnOccac();
            LazyLayoutAnimation animation = this.f5516l.getAnimation(getKey(), i10);
            if (animation != null) {
                long jM717getPlacementDeltanOccac = animation.m717getPlacementDeltanOccac();
                long jIntOffset = o4.r.IntOffset(o4.q.m5720getXimpl(jMo707getOffsetnOccac) + o4.q.m5720getXimpl(jM717getPlacementDeltanOccac), o4.q.m5721getYimpl(jMo707getOffsetnOccac) + o4.q.m5721getYimpl(jM717getPlacementDeltanOccac));
                if ((a(jMo707getOffsetnOccac) <= iB && a(jIntOffset) <= iB) || (a(jMo707getOffsetnOccac) >= i11 && a(jIntOffset) >= i11)) {
                    animation.cancelPlacementAnimation();
                }
                jMo707getOffsetnOccac = jIntOffset;
            }
            if (this.f5509e) {
                if (this.f5507c) {
                    iM5720getXimpl = o4.q.m5720getXimpl(jMo707getOffsetnOccac);
                } else {
                    iM5720getXimpl = (this.f5519o - o4.q.m5720getXimpl(jMo707getOffsetnOccac)) - b(h1Var);
                }
                if (this.f5507c) {
                    iM5721getYimpl = (this.f5519o - o4.q.m5721getYimpl(jMo707getOffsetnOccac)) - b(h1Var);
                } else {
                    iM5721getYimpl = o4.q.m5721getYimpl(jMo707getOffsetnOccac);
                }
                jMo707getOffsetnOccac = o4.r.IntOffset(iM5720getXimpl, iM5721getYimpl);
            }
            long j10 = this.f5514j;
            long jIntOffset2 = o4.r.IntOffset(o4.q.m5720getXimpl(jMo707getOffsetnOccac) + o4.q.m5720getXimpl(j10), o4.q.m5721getYimpl(jMo707getOffsetnOccac) + o4.q.m5721getYimpl(j10));
            if (this.f5507c) {
                aVar2 = aVar;
                h1.a.m3013placeWithLayeraW9wM$default(aVar2, h1Var, jIntOffset2, 0.0f, null, 6, null);
            } else {
                aVar2 = aVar;
                h1.a.m3012placeRelativeWithLayeraW9wM$default(aVar2, h1Var, jIntOffset2, 0.0f, null, 6, null);
            }
            i10++;
            aVar = aVar2;
        }
    }

    public final void position(int i10, int i11, int i12, int i13, int i14, int i15) {
        boolean z10 = this.f5507c;
        this.f5519o = z10 ? i13 : i12;
        if (!z10) {
            i12 = i13;
        }
        if (z10 && this.f5510f == LayoutDirection.Rtl) {
            i11 = (i12 - i11) - this.f5508d;
        }
        this.f5523s = z10 ? o4.r.IntOffset(i11, i10) : o4.r.IntOffset(i10, i11);
        this.f5524t = i14;
        this.f5525u = i15;
        this.f5520p = -this.f5511g;
        this.f5521q = this.f5519o + this.f5512h;
    }

    public final void setNonScrollableItem(boolean z10) {
        this.f5526v = z10;
    }

    public s(int i10, Object obj, boolean z10, int i11, int i12, boolean z11, LayoutDirection layoutDirection, int i13, int i14, List list, long j10, Object obj2, i iVar) {
        this.f5505a = i10;
        this.f5506b = obj;
        this.f5507c = z10;
        this.f5508d = i11;
        this.f5509e = z11;
        this.f5510f = layoutDirection;
        this.f5511g = i13;
        this.f5512h = i14;
        this.f5513i = list;
        this.f5514j = j10;
        this.f5515k = obj2;
        this.f5516l = iVar;
        this.f5519o = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i15 = 0; i15 < size; i15++) {
            h1 h1Var = (h1) list.get(i15);
            iMax = Math.max(iMax, this.f5507c ? h1Var.getHeight() : h1Var.getWidth());
        }
        this.f5517m = iMax;
        this.f5518n = kotlin.ranges.f.coerceAtLeast(i12 + iMax, 0);
        this.f5522r = this.f5507c ? o4.v.IntSize(this.f5508d, iMax) : o4.v.IntSize(iMax, this.f5508d);
        this.f5523s = o4.q.Companion.m5730getZeronOccac();
        this.f5524t = -1;
        this.f5525u = -1;
    }
}
