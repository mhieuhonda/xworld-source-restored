package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.ui.layout.h1;
import java.util.List;
import kotlin.collections.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class r implements f {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f5796i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f5797j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5798k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5799l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5800m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5801n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5802o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5803p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5804q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5805r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f5806s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f5807t;

    public r(int i10, @NotNull Object obj, @NotNull List<? extends h1> list, boolean z10, int i11, int i12, int i13, int i14, int i15, Object obj2, @NotNull g gVar) {
        Integer numValueOf;
        this.f5788a = i10;
        this.f5789b = obj;
        this.f5790c = list;
        this.f5791d = z10;
        this.f5792e = i12;
        this.f5793f = i13;
        this.f5794g = i14;
        this.f5795h = i15;
        this.f5796i = obj2;
        this.f5797j = gVar;
        int i16 = 1;
        Integer num = null;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            h1 h1Var = list.get(0);
            numValueOf = Integer.valueOf(z10 ? h1Var.getHeight() : h1Var.getWidth());
            int lastIndex = f0.getLastIndex(list);
            if (1 <= lastIndex) {
                int i17 = 1;
                while (true) {
                    h1 h1Var2 = list.get(i17);
                    Integer numValueOf2 = Integer.valueOf(this.f5791d ? h1Var2.getHeight() : h1Var2.getWidth());
                    numValueOf = numValueOf2.compareTo(numValueOf) > 0 ? numValueOf2 : numValueOf;
                    if (i17 == lastIndex) {
                        break;
                    } else {
                        i17++;
                    }
                }
            }
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        this.f5799l = iIntValue;
        this.f5800m = kotlin.ranges.f.coerceAtLeast(iIntValue + i11, 0);
        List list2 = this.f5790c;
        if (!list2.isEmpty()) {
            h1 h1Var3 = (h1) list2.get(0);
            Integer numValueOf3 = Integer.valueOf(this.f5791d ? h1Var3.getWidth() : h1Var3.getHeight());
            int lastIndex2 = f0.getLastIndex(list2);
            if (1 <= lastIndex2) {
                while (true) {
                    h1 h1Var4 = (h1) list2.get(i16);
                    Integer numValueOf4 = Integer.valueOf(this.f5791d ? h1Var4.getWidth() : h1Var4.getHeight());
                    numValueOf3 = numValueOf4.compareTo(numValueOf3) > 0 ? numValueOf4 : numValueOf3;
                    if (i16 == lastIndex2) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            num = numValueOf3;
        }
        int iIntValue2 = num != null ? num.intValue() : 0;
        this.f5801n = iIntValue2;
        this.f5802o = -1;
        this.f5806s = this.f5791d ? o4.v.IntSize(iIntValue2, this.f5799l) : o4.v.IntSize(this.f5799l, iIntValue2);
        this.f5807t = o4.q.Companion.m5730getZeronOccac();
    }

    public final int a(long j10) {
        return this.f5791d ? o4.q.m5721getYimpl(j10) : o4.q.m5720getXimpl(j10);
    }

    public final void applyScrollDelta(int i10) {
        if (this.f5805r) {
            return;
        }
        long jMo758getOffsetnOccac = mo758getOffsetnOccac();
        int iM5720getXimpl = this.f5791d ? o4.q.m5720getXimpl(jMo758getOffsetnOccac) : o4.q.m5720getXimpl(jMo758getOffsetnOccac) + i10;
        boolean z10 = this.f5791d;
        int iM5721getYimpl = o4.q.m5721getYimpl(jMo758getOffsetnOccac);
        if (z10) {
            iM5721getYimpl += i10;
        }
        this.f5807t = o4.r.IntOffset(iM5720getXimpl, iM5721getYimpl);
        int placeablesCount = getPlaceablesCount();
        for (int i11 = 0; i11 < placeablesCount; i11++) {
            LazyLayoutAnimation animation = this.f5797j.getAnimation(getKey(), i11);
            if (animation != null) {
                long jM718getRawOffsetnOccac = animation.m718getRawOffsetnOccac();
                int iM5720getXimpl2 = this.f5791d ? o4.q.m5720getXimpl(jM718getRawOffsetnOccac) : Integer.valueOf(o4.q.m5720getXimpl(jM718getRawOffsetnOccac) + i10).intValue();
                boolean z11 = this.f5791d;
                int iM5721getYimpl2 = o4.q.m5721getYimpl(jM718getRawOffsetnOccac);
                if (z11) {
                    iM5721getYimpl2 += i10;
                }
                animation.m720setRawOffsetgyyYBs(o4.r.IntOffset(iM5720getXimpl2, iM5721getYimpl2));
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.f
    public Object getContentType() {
        return this.f5796i;
    }

    public final int getCrossAxisOffset() {
        return this.f5791d ? o4.q.m5720getXimpl(mo758getOffsetnOccac()) : o4.q.m5721getYimpl(mo758getOffsetnOccac());
    }

    public final int getCrossAxisSize() {
        return this.f5801n;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.f
    public int getIndex() {
        return this.f5788a;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.f
    @NotNull
    public Object getKey() {
        return this.f5789b;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.f
    public int getLane() {
        return this.f5792e;
    }

    public final int getMainAxisOffset() {
        return !this.f5791d ? o4.q.m5720getXimpl(mo758getOffsetnOccac()) : o4.q.m5721getYimpl(mo758getOffsetnOccac());
    }

    public final int getMainAxisSize() {
        return this.f5799l;
    }

    public final boolean getNonScrollableItem() {
        return this.f5805r;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.f
    /* JADX INFO: renamed from: getOffset-nOcc-ac */
    public long mo758getOffsetnOccac() {
        return this.f5807t;
    }

    public final Object getParentData(int i10) {
        return ((h1) this.f5790c.get(i10)).getParentData();
    }

    public final int getPlaceablesCount() {
        return this.f5790c.size();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.f
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public long mo759getSizeYbymL2g() {
        return this.f5806s;
    }

    public final int getSizeWithSpacings() {
        return this.f5800m;
    }

    public final int getSpan() {
        return this.f5793f;
    }

    public final boolean isVertical() {
        return this.f5791d;
    }

    public final boolean isVisible() {
        return this.f5798k;
    }

    public final void place(@NotNull h1.a aVar, @NotNull o oVar) {
        if (this.f5802o == -1) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list = this.f5790c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            h1 h1Var = (h1) list.get(i10);
            int height = this.f5803p - (this.f5791d ? h1Var.getHeight() : h1Var.getWidth());
            int i11 = this.f5804q;
            long jMo758getOffsetnOccac = mo758getOffsetnOccac();
            LazyLayoutAnimation animation = this.f5797j.getAnimation(getKey(), i10);
            if (animation != null) {
                long jM717getPlacementDeltanOccac = animation.m717getPlacementDeltanOccac();
                long jIntOffset = o4.r.IntOffset(o4.q.m5720getXimpl(jMo758getOffsetnOccac) + o4.q.m5720getXimpl(jM717getPlacementDeltanOccac), o4.q.m5721getYimpl(jMo758getOffsetnOccac) + o4.q.m5721getYimpl(jM717getPlacementDeltanOccac));
                if ((a(jMo758getOffsetnOccac) <= height && a(jIntOffset) <= height) || (a(jMo758getOffsetnOccac) >= i11 && a(jIntOffset) >= i11)) {
                    animation.cancelPlacementAnimation();
                }
                jMo758getOffsetnOccac = jIntOffset;
            }
            if (oVar.getReverseLayout()) {
                jMo758getOffsetnOccac = o4.r.IntOffset(this.f5791d ? o4.q.m5720getXimpl(jMo758getOffsetnOccac) : (this.f5802o - o4.q.m5720getXimpl(jMo758getOffsetnOccac)) - (this.f5791d ? h1Var.getHeight() : h1Var.getWidth()), this.f5791d ? (this.f5802o - o4.q.m5721getYimpl(jMo758getOffsetnOccac)) - (this.f5791d ? h1Var.getHeight() : h1Var.getWidth()) : o4.q.m5721getYimpl(jMo758getOffsetnOccac));
            }
            long jM762getContentOffsetnOccac = oVar.m762getContentOffsetnOccac();
            h1.a.m3012placeRelativeWithLayeraW9wM$default(aVar, h1Var, o4.r.IntOffset(o4.q.m5720getXimpl(jMo758getOffsetnOccac) + o4.q.m5720getXimpl(jM762getContentOffsetnOccac), o4.q.m5721getYimpl(jMo758getOffsetnOccac) + o4.q.m5721getYimpl(jM762getContentOffsetnOccac)), 0.0f, null, 6, null);
        }
    }

    public final void position(int i10, int i11, int i12) {
        this.f5802o = i12;
        this.f5803p = -this.f5794g;
        this.f5804q = i12 + this.f5795h;
        this.f5807t = this.f5791d ? o4.r.IntOffset(i11, i10) : o4.r.IntOffset(i10, i11);
    }

    public final void setNonScrollableItem(boolean z10) {
        this.f5805r = z10;
    }

    public final void setVisible(boolean z10) {
        this.f5798k = z10;
    }

    @NotNull
    public String toString() {
        return super.toString();
    }
}
