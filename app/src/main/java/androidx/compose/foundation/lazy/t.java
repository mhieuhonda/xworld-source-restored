package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimationKt;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.m4;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t implements n {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f5826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.b f5828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.InterfaceC0137c f5829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LayoutDirection f5830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5834j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f5835k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f5836l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f5837m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k f5838n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5839o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5840p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f5841q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f5842r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5843s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5844t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5845u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5846v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int[] f5847w;

    public /* synthetic */ t(int i10, List list, boolean z10, c.b bVar, c.InterfaceC0137c interfaceC0137c, LayoutDirection layoutDirection, boolean z11, int i11, int i12, int i13, long j10, Object obj, Object obj2, k kVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, list, z10, bVar, interfaceC0137c, layoutDirection, z11, i11, i12, i13, j10, obj, obj2, kVar);
    }

    public final int a(long j10) {
        return this.f5827c ? o4.q.m5721getYimpl(j10) : o4.q.m5720getXimpl(j10);
    }

    public final void applyScrollDelta(int i10, boolean z10) {
        if (this.f5843s) {
            return;
        }
        this.f5839o = getOffset() + i10;
        int length = this.f5847w.length;
        for (int i11 = 0; i11 < length; i11++) {
            boolean z11 = this.f5827c;
            if ((z11 && i11 % 2 == 1) || (!z11 && i11 % 2 == 0)) {
                int[] iArr = this.f5847w;
                iArr[i11] = iArr[i11] + i10;
            }
        }
        if (z10) {
            int placeablesCount = getPlaceablesCount();
            for (int i12 = 0; i12 < placeablesCount; i12++) {
                LazyLayoutAnimation animation = this.f5838n.getAnimation(getKey(), i12);
                if (animation != null) {
                    long jM718getRawOffsetnOccac = animation.m718getRawOffsetnOccac();
                    int iM5720getXimpl = this.f5827c ? o4.q.m5720getXimpl(jM718getRawOffsetnOccac) : Integer.valueOf(o4.q.m5720getXimpl(jM718getRawOffsetnOccac) + i10).intValue();
                    boolean z12 = this.f5827c;
                    int iM5721getYimpl = o4.q.m5721getYimpl(jM718getRawOffsetnOccac);
                    if (z12) {
                        iM5721getYimpl += i10;
                    }
                    animation.m720setRawOffsetgyyYBs(o4.r.IntOffset(iM5720getXimpl, iM5721getYimpl));
                }
            }
        }
    }

    public final int b(h1 h1Var) {
        return this.f5827c ? h1Var.getHeight() : h1Var.getWidth();
    }

    @Override // androidx.compose.foundation.lazy.n
    public Object getContentType() {
        return this.f5837m;
    }

    public final int getCrossAxisSize() {
        return this.f5842r;
    }

    @Override // androidx.compose.foundation.lazy.n
    public int getIndex() {
        return this.f5825a;
    }

    @Override // androidx.compose.foundation.lazy.n
    @NotNull
    public Object getKey() {
        return this.f5836l;
    }

    public final boolean getNonScrollableItem() {
        return this.f5843s;
    }

    @Override // androidx.compose.foundation.lazy.n
    public int getOffset() {
        return this.f5839o;
    }

    /* JADX INFO: renamed from: getOffset-Bjo55l4, reason: not valid java name */
    public final long m777getOffsetBjo55l4(int i10) {
        int[] iArr = this.f5847w;
        int i11 = i10 * 2;
        return o4.r.IntOffset(iArr[i11], iArr[i11 + 1]);
    }

    public final Object getParentData(int i10) {
        return ((h1) this.f5826b.get(i10)).getParentData();
    }

    public final int getPlaceablesCount() {
        return this.f5826b.size();
    }

    @Override // androidx.compose.foundation.lazy.n
    public int getSize() {
        return this.f5840p;
    }

    public final int getSizeWithSpacings() {
        return this.f5841q;
    }

    public final boolean isVertical() {
        return this.f5827c;
    }

    public final void place(@NotNull h1.a aVar, boolean z10) {
        Function1<m4, Unit> defaultLayerBlock;
        h1.a aVar2;
        int iM5720getXimpl;
        int iM5721getYimpl;
        if (this.f5844t == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int placeablesCount = getPlaceablesCount();
        int i10 = 0;
        while (i10 < placeablesCount) {
            h1 h1Var = (h1) this.f5826b.get(i10);
            int iB = this.f5845u - b(h1Var);
            int i11 = this.f5846v;
            long jM777getOffsetBjo55l4 = m777getOffsetBjo55l4(i10);
            LazyLayoutAnimation animation = this.f5838n.getAnimation(getKey(), i10);
            if (animation != null) {
                if (z10) {
                    animation.m719setLookaheadOffsetgyyYBs(jM777getOffsetBjo55l4);
                } else {
                    if (!o4.q.m5719equalsimpl0(animation.m716getLookaheadOffsetnOccac(), LazyLayoutAnimation.Companion.m721getNotInitializednOccac())) {
                        jM777getOffsetBjo55l4 = animation.m716getLookaheadOffsetnOccac();
                    }
                    long jM717getPlacementDeltanOccac = animation.m717getPlacementDeltanOccac();
                    long jIntOffset = o4.r.IntOffset(o4.q.m5720getXimpl(jM777getOffsetBjo55l4) + o4.q.m5720getXimpl(jM717getPlacementDeltanOccac), o4.q.m5721getYimpl(jM777getOffsetBjo55l4) + o4.q.m5721getYimpl(jM717getPlacementDeltanOccac));
                    if ((a(jM777getOffsetBjo55l4) <= iB && a(jIntOffset) <= iB) || (a(jM777getOffsetBjo55l4) >= i11 && a(jIntOffset) >= i11)) {
                        animation.cancelPlacementAnimation();
                    }
                    jM777getOffsetBjo55l4 = jIntOffset;
                }
                defaultLayerBlock = animation.getLayerBlock();
            } else {
                defaultLayerBlock = LazyLayoutAnimationKt.getDefaultLayerBlock();
            }
            Function1<m4, Unit> function1 = defaultLayerBlock;
            if (this.f5831g) {
                if (this.f5827c) {
                    iM5720getXimpl = o4.q.m5720getXimpl(jM777getOffsetBjo55l4);
                } else {
                    iM5720getXimpl = (this.f5844t - o4.q.m5720getXimpl(jM777getOffsetBjo55l4)) - b(h1Var);
                }
                if (this.f5827c) {
                    iM5721getYimpl = (this.f5844t - o4.q.m5721getYimpl(jM777getOffsetBjo55l4)) - b(h1Var);
                } else {
                    iM5721getYimpl = o4.q.m5721getYimpl(jM777getOffsetBjo55l4);
                }
                jM777getOffsetBjo55l4 = o4.r.IntOffset(iM5720getXimpl, iM5721getYimpl);
            }
            long j10 = this.f5835k;
            long jIntOffset2 = o4.r.IntOffset(o4.q.m5720getXimpl(jM777getOffsetBjo55l4) + o4.q.m5720getXimpl(j10), o4.q.m5721getYimpl(jM777getOffsetBjo55l4) + o4.q.m5721getYimpl(j10));
            if (this.f5827c) {
                aVar2 = aVar;
                h1.a.m3013placeWithLayeraW9wM$default(aVar2, h1Var, jIntOffset2, 0.0f, function1, 2, null);
            } else {
                aVar2 = aVar;
                h1.a.m3012placeRelativeWithLayeraW9wM$default(aVar2, h1Var, jIntOffset2, 0.0f, function1, 2, null);
            }
            i10++;
            aVar = aVar2;
        }
    }

    public final void position(int i10, int i11, int i12) {
        int width;
        this.f5839o = i10;
        this.f5844t = this.f5827c ? i12 : i11;
        List list = this.f5826b;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            h1 h1Var = (h1) list.get(i13);
            int i14 = i13 * 2;
            if (this.f5827c) {
                int[] iArr = this.f5847w;
                c.b bVar = this.f5828d;
                if (bVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
                iArr[i14] = bVar.align(h1Var.getWidth(), i11, this.f5830f);
                this.f5847w[i14 + 1] = i10;
                width = h1Var.getHeight();
            } else {
                int[] iArr2 = this.f5847w;
                iArr2[i14] = i10;
                int i15 = i14 + 1;
                c.InterfaceC0137c interfaceC0137c = this.f5829e;
                if (interfaceC0137c == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
                iArr2[i15] = interfaceC0137c.align(h1Var.getHeight(), i12);
                width = h1Var.getWidth();
            }
            i10 += width;
        }
        this.f5845u = -this.f5832h;
        this.f5846v = this.f5844t + this.f5833i;
    }

    public final void setNonScrollableItem(boolean z10) {
        this.f5843s = z10;
    }

    public t(int i10, List list, boolean z10, c.b bVar, c.InterfaceC0137c interfaceC0137c, LayoutDirection layoutDirection, boolean z11, int i11, int i12, int i13, long j10, Object obj, Object obj2, k kVar) {
        this.f5825a = i10;
        this.f5826b = list;
        this.f5827c = z10;
        this.f5828d = bVar;
        this.f5829e = interfaceC0137c;
        this.f5830f = layoutDirection;
        this.f5831g = z11;
        this.f5832h = i11;
        this.f5833i = i12;
        this.f5834j = i13;
        this.f5835k = j10;
        this.f5836l = obj;
        this.f5837m = obj2;
        this.f5838n = kVar;
        this.f5844t = Integer.MIN_VALUE;
        int size = list.size();
        int height = 0;
        int iMax = 0;
        for (int i14 = 0; i14 < size; i14++) {
            h1 h1Var = (h1) list.get(i14);
            height += this.f5827c ? h1Var.getHeight() : h1Var.getWidth();
            iMax = Math.max(iMax, !this.f5827c ? h1Var.getHeight() : h1Var.getWidth());
        }
        this.f5840p = height;
        this.f5841q = kotlin.ranges.f.coerceAtLeast(getSize() + this.f5834j, 0);
        this.f5842r = iMax;
        this.f5847w = new int[this.f5826b.size() * 2];
    }
}
