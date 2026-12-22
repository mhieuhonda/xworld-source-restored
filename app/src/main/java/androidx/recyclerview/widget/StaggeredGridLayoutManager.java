package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.y.b {

    @Deprecated
    public static final int GAP_HANDLING_LAZY = 1;
    public static final int GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS = 2;
    public static final int GAP_HANDLING_NONE = 0;
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d[] f14733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f14734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f14735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f14738g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BitSet f14741j;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f14746o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f14747p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public SavedState f14748q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f14749r;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int[] f14754w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14732a = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14739h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14740i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14742k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14743l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LazySpanLookup f14744m = new LazySpanLookup();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f14745n = 2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Rect f14750s = new Rect();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final b f14751t = new b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f14752u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f14753v = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Runnable f14755x = new a();

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean mAnchorLayoutFromEnd;
        int mAnchorPosition;
        List<LazySpanLookup.FullSpanItem> mFullSpanItems;
        boolean mLastLayoutRTL;
        boolean mReverseLayout;
        int[] mSpanLookup;
        int mSpanLookupSize;
        int[] mSpanOffsets;
        int mSpanOffsetsSize;
        int mVisibleAnchorPosition;

        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public void invalidateAnchorPositionInfo() {
            this.mSpanOffsets = null;
            this.mSpanOffsetsSize = 0;
            this.mAnchorPosition = -1;
            this.mVisibleAnchorPosition = -1;
        }

        public void invalidateSpanInfo() {
            this.mSpanOffsets = null;
            this.mSpanOffsetsSize = 0;
            this.mSpanLookupSize = 0;
            this.mSpanLookup = null;
            this.mFullSpanItems = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mVisibleAnchorPosition);
            parcel.writeInt(this.mSpanOffsetsSize);
            if (this.mSpanOffsetsSize > 0) {
                parcel.writeIntArray(this.mSpanOffsets);
            }
            parcel.writeInt(this.mSpanLookupSize);
            if (this.mSpanLookupSize > 0) {
                parcel.writeIntArray(this.mSpanLookup);
            }
            parcel.writeInt(this.mReverseLayout ? 1 : 0);
            parcel.writeInt(this.mAnchorLayoutFromEnd ? 1 : 0);
            parcel.writeInt(this.mLastLayoutRTL ? 1 : 0);
            parcel.writeList(this.mFullSpanItems);
        }

        public SavedState(Parcel parcel) {
            this.mAnchorPosition = parcel.readInt();
            this.mVisibleAnchorPosition = parcel.readInt();
            int i10 = parcel.readInt();
            this.mSpanOffsetsSize = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.mSpanOffsets = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.mSpanLookupSize = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.mSpanLookup = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.mReverseLayout = parcel.readInt() == 1;
            this.mAnchorLayoutFromEnd = parcel.readInt() == 1;
            this.mLastLayoutRTL = parcel.readInt() == 1;
            this.mFullSpanItems = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.mSpanOffsetsSize = savedState.mSpanOffsetsSize;
            this.mAnchorPosition = savedState.mAnchorPosition;
            this.mVisibleAnchorPosition = savedState.mVisibleAnchorPosition;
            this.mSpanOffsets = savedState.mSpanOffsets;
            this.mSpanLookupSize = savedState.mSpanLookupSize;
            this.mSpanLookup = savedState.mSpanLookup;
            this.mReverseLayout = savedState.mReverseLayout;
            this.mAnchorLayoutFromEnd = savedState.mAnchorLayoutFromEnd;
            this.mLastLayoutRTL = savedState.mLastLayoutRTL;
            this.mFullSpanItems = savedState.mFullSpanItems;
        }
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m();
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f14762d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f14763e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f14764f;

        public b() {
            c();
        }

        public void a() {
            this.f14760b = this.f14761c ? StaggeredGridLayoutManager.this.f14734c.getEndAfterPadding() : StaggeredGridLayoutManager.this.f14734c.getStartAfterPadding();
        }

        public void b(int i10) {
            if (this.f14761c) {
                this.f14760b = StaggeredGridLayoutManager.this.f14734c.getEndAfterPadding() - i10;
            } else {
                this.f14760b = StaggeredGridLayoutManager.this.f14734c.getStartAfterPadding() + i10;
            }
        }

        public void c() {
            this.f14759a = -1;
            this.f14760b = Integer.MIN_VALUE;
            this.f14761c = false;
            this.f14762d = false;
            this.f14763e = false;
            int[] iArr = this.f14764f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        public void d(d[] dVarArr) {
            int length = dVarArr.length;
            int[] iArr = this.f14764f;
            if (iArr == null || iArr.length < length) {
                this.f14764f = new int[StaggeredGridLayoutManager.this.f14733b.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f14764f[i10] = dVarArr[i10].m(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.p {
        public static final int INVALID_SPAN_ID = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d f14766e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f14767f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int getSpanIndex() {
            d dVar = this.f14766e;
            if (dVar == null) {
                return -1;
            }
            return dVar.f14772e;
        }

        public boolean isFullSpan() {
            return this.f14767f;
        }

        public void setFullSpan(boolean z10) {
            this.f14767f = z10;
        }

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(RecyclerView.p pVar) {
            super(pVar);
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f14768a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14769b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14770c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14771d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f14772e;

        public d(int i10) {
            this.f14772e = i10;
        }

        public void a(View view) {
            c cVarK = k(view);
            cVarK.f14766e = this;
            this.f14768a.add(view);
            this.f14770c = Integer.MIN_VALUE;
            if (this.f14768a.size() == 1) {
                this.f14769b = Integer.MIN_VALUE;
            }
            if (cVarK.isItemRemoved() || cVarK.isItemChanged()) {
                this.f14771d += StaggeredGridLayoutManager.this.f14734c.getDecoratedMeasurement(view);
            }
        }

        public void b(boolean z10, int i10) {
            int iJ = z10 ? j(Integer.MIN_VALUE) : m(Integer.MIN_VALUE);
            e();
            if (iJ == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || iJ >= StaggeredGridLayoutManager.this.f14734c.getEndAfterPadding()) {
                if (z10 || iJ <= StaggeredGridLayoutManager.this.f14734c.getStartAfterPadding()) {
                    if (i10 != Integer.MIN_VALUE) {
                        iJ += i10;
                    }
                    this.f14770c = iJ;
                    this.f14769b = iJ;
                }
            }
        }

        public void c() {
            LazySpanLookup.FullSpanItem fullSpanItem;
            ArrayList arrayList = this.f14768a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            c cVarK = k(view);
            this.f14770c = StaggeredGridLayoutManager.this.f14734c.getDecoratedEnd(view);
            if (cVarK.f14767f && (fullSpanItem = StaggeredGridLayoutManager.this.f14744m.getFullSpanItem(cVarK.getViewLayoutPosition())) != null && fullSpanItem.mGapDir == 1) {
                this.f14770c += fullSpanItem.getGapForSpan(this.f14772e);
            }
        }

        public void d() {
            LazySpanLookup.FullSpanItem fullSpanItem;
            View view = (View) this.f14768a.get(0);
            c cVarK = k(view);
            this.f14769b = StaggeredGridLayoutManager.this.f14734c.getDecoratedStart(view);
            if (cVarK.f14767f && (fullSpanItem = StaggeredGridLayoutManager.this.f14744m.getFullSpanItem(cVarK.getViewLayoutPosition())) != null && fullSpanItem.mGapDir == -1) {
                this.f14769b -= fullSpanItem.getGapForSpan(this.f14772e);
            }
        }

        public void e() {
            this.f14768a.clear();
            n();
            this.f14771d = 0;
        }

        public int f(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int startAfterPadding = StaggeredGridLayoutManager.this.f14734c.getStartAfterPadding();
            int endAfterPadding = StaggeredGridLayoutManager.this.f14734c.getEndAfterPadding();
            int i12 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = (View) this.f14768a.get(i10);
                int decoratedStart = StaggeredGridLayoutManager.this.f14734c.getDecoratedStart(view);
                int decoratedEnd = StaggeredGridLayoutManager.this.f14734c.getDecoratedEnd(view);
                boolean z13 = false;
                boolean z14 = !z12 ? decoratedStart >= endAfterPadding : decoratedStart > endAfterPadding;
                if (!z12 ? decoratedEnd > startAfterPadding : decoratedEnd >= startAfterPadding) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (z10 && z11) {
                        if (decoratedStart >= startAfterPadding && decoratedEnd <= endAfterPadding) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (decoratedStart < startAfterPadding || decoratedEnd > endAfterPadding) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    }
                }
                i10 += i12;
            }
            return -1;
        }

        public int findFirstCompletelyVisibleItemPosition() {
            return StaggeredGridLayoutManager.this.f14739h ? h(this.f14768a.size() - 1, -1, true) : h(0, this.f14768a.size(), true);
        }

        public int findFirstPartiallyVisibleItemPosition() {
            return StaggeredGridLayoutManager.this.f14739h ? g(this.f14768a.size() - 1, -1, true) : g(0, this.f14768a.size(), true);
        }

        public int findFirstVisibleItemPosition() {
            return StaggeredGridLayoutManager.this.f14739h ? h(this.f14768a.size() - 1, -1, false) : h(0, this.f14768a.size(), false);
        }

        public int findLastCompletelyVisibleItemPosition() {
            return StaggeredGridLayoutManager.this.f14739h ? h(0, this.f14768a.size(), true) : h(this.f14768a.size() - 1, -1, true);
        }

        public int findLastPartiallyVisibleItemPosition() {
            return StaggeredGridLayoutManager.this.f14739h ? g(0, this.f14768a.size(), true) : g(this.f14768a.size() - 1, -1, true);
        }

        public int findLastVisibleItemPosition() {
            return StaggeredGridLayoutManager.this.f14739h ? h(0, this.f14768a.size(), false) : h(this.f14768a.size() - 1, -1, false);
        }

        public int g(int i10, int i11, boolean z10) {
            return f(i10, i11, false, false, z10);
        }

        public int getDeletedSize() {
            return this.f14771d;
        }

        public View getFocusableViewAfter(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f14768a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f14768a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f14739h && staggeredGridLayoutManager.getPosition(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f14739h && staggeredGridLayoutManager2.getPosition(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f14768a.size();
            int i12 = 0;
            while (i12 < size2) {
                View view3 = (View) this.f14768a.get(i12);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f14739h && staggeredGridLayoutManager3.getPosition(view3) <= i10) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f14739h && staggeredGridLayoutManager4.getPosition(view3) >= i10) || !view3.hasFocusable()) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        public int h(int i10, int i11, boolean z10) {
            return f(i10, i11, z10, true, false);
        }

        public int i() {
            int i10 = this.f14770c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f14770c;
        }

        public int j(int i10) {
            int i11 = this.f14770c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f14768a.size() == 0) {
                return i10;
            }
            c();
            return this.f14770c;
        }

        public c k(View view) {
            return (c) view.getLayoutParams();
        }

        public int l() {
            int i10 = this.f14769b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f14769b;
        }

        public int m(int i10) {
            int i11 = this.f14769b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f14768a.size() == 0) {
                return i10;
            }
            d();
            return this.f14769b;
        }

        public void n() {
            this.f14769b = Integer.MIN_VALUE;
            this.f14770c = Integer.MIN_VALUE;
        }

        public void o(int i10) {
            int i11 = this.f14769b;
            if (i11 != Integer.MIN_VALUE) {
                this.f14769b = i11 + i10;
            }
            int i12 = this.f14770c;
            if (i12 != Integer.MIN_VALUE) {
                this.f14770c = i12 + i10;
            }
        }

        public void p() {
            int size = this.f14768a.size();
            View view = (View) this.f14768a.remove(size - 1);
            c cVarK = k(view);
            cVarK.f14766e = null;
            if (cVarK.isItemRemoved() || cVarK.isItemChanged()) {
                this.f14771d -= StaggeredGridLayoutManager.this.f14734c.getDecoratedMeasurement(view);
            }
            if (size == 1) {
                this.f14769b = Integer.MIN_VALUE;
            }
            this.f14770c = Integer.MIN_VALUE;
        }

        public void q() {
            View view = (View) this.f14768a.remove(0);
            c cVarK = k(view);
            cVarK.f14766e = null;
            if (this.f14768a.size() == 0) {
                this.f14770c = Integer.MIN_VALUE;
            }
            if (cVarK.isItemRemoved() || cVarK.isItemChanged()) {
                this.f14771d -= StaggeredGridLayoutManager.this.f14734c.getDecoratedMeasurement(view);
            }
            this.f14769b = Integer.MIN_VALUE;
        }

        public void r(View view) {
            c cVarK = k(view);
            cVarK.f14766e = this;
            this.f14768a.add(0, view);
            this.f14769b = Integer.MIN_VALUE;
            if (this.f14768a.size() == 1) {
                this.f14770c = Integer.MIN_VALUE;
            }
            if (cVarK.isItemRemoved() || cVarK.isItemChanged()) {
                this.f14771d += StaggeredGridLayoutManager.this.f14734c.getDecoratedMeasurement(view);
            }
        }

        public void s(int i10) {
            this.f14769b = i10;
            this.f14770c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.o.d properties = RecyclerView.o.getProperties(context, attributeSet, i10, i11);
        setOrientation(properties.orientation);
        setSpanCount(properties.spanCount);
        setReverseLayout(properties.reverseLayout);
        this.f14738g = new l();
        t();
    }

    private void L(View view, int i10, int i11, boolean z10) {
        calculateItemDecorationsForChild(view, this.f14750s);
        c cVar = (c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.f14750s;
        int iE0 = e0(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.f14750s;
        int iE02 = e0(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z10 ? shouldReMeasureChild(view, iE0, iE02, cVar) : shouldMeasureChild(view, iE0, iE02, cVar)) {
            view.measure(iE0, iE02);
        }
    }

    private void V() {
        if (this.f14736e == 1 || !isLayoutRTL()) {
            this.f14740i = this.f14739h;
        } else {
            this.f14740i = !this.f14739h;
        }
    }

    private int convertFocusDirectionToLayoutDirection(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 17 ? i10 != 33 ? i10 != 66 ? (i10 == 130 && this.f14736e == 1) ? 1 : Integer.MIN_VALUE : this.f14736e == 0 ? 1 : Integer.MIN_VALUE : this.f14736e == 1 ? -1 : Integer.MIN_VALUE : this.f14736e == 0 ? -1 : Integer.MIN_VALUE : (this.f14736e != 1 && isLayoutRTL()) ? -1 : 1 : (this.f14736e != 1 && isLayoutRTL()) ? 1 : -1;
    }

    private int o(RecyclerView.z zVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return t.a(zVar, this.f14734c, x(!this.f14753v), w(!this.f14753v), this, this.f14753v);
    }

    private int p(RecyclerView.z zVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return t.b(zVar, this.f14734c, x(!this.f14753v), w(!this.f14753v), this, this.f14753v, this.f14740i);
    }

    private int q(RecyclerView.z zVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return t.c(zVar, this.f14734c, x(!this.f14753v), w(!this.f14753v), this, this.f14753v);
    }

    public final void A(RecyclerView.v vVar, RecyclerView.z zVar, boolean z10) {
        int endAfterPadding;
        int iE = E(Integer.MIN_VALUE);
        if (iE != Integer.MIN_VALUE && (endAfterPadding = this.f14734c.getEndAfterPadding() - iE) > 0) {
            int i10 = endAfterPadding - (-scrollBy(-endAfterPadding, vVar, zVar));
            if (!z10 || i10 <= 0) {
                return;
            }
            this.f14734c.offsetChildren(i10);
        }
    }

    public final void B(RecyclerView.v vVar, RecyclerView.z zVar, boolean z10) {
        int startAfterPadding;
        int iH = H(Integer.MAX_VALUE);
        if (iH != Integer.MAX_VALUE && (startAfterPadding = iH - this.f14734c.getStartAfterPadding()) > 0) {
            int iScrollBy = startAfterPadding - scrollBy(startAfterPadding, vVar, zVar);
            if (!z10 || iScrollBy <= 0) {
                return;
            }
            this.f14734c.offsetChildren(-iScrollBy);
        }
    }

    public int C() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public int D() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public final int E(int i10) {
        int iJ = this.f14733b[0].j(i10);
        for (int i11 = 1; i11 < this.f14732a; i11++) {
            int iJ2 = this.f14733b[i11].j(i10);
            if (iJ2 > iJ) {
                iJ = iJ2;
            }
        }
        return iJ;
    }

    public final int F(int i10) {
        int iM = this.f14733b[0].m(i10);
        for (int i11 = 1; i11 < this.f14732a; i11++) {
            int iM2 = this.f14733b[i11].m(i10);
            if (iM2 > iM) {
                iM = iM2;
            }
        }
        return iM;
    }

    public final int G(int i10) {
        int iJ = this.f14733b[0].j(i10);
        for (int i11 = 1; i11 < this.f14732a; i11++) {
            int iJ2 = this.f14733b[i11].j(i10);
            if (iJ2 < iJ) {
                iJ = iJ2;
            }
        }
        return iJ;
    }

    public final int H(int i10) {
        int iM = this.f14733b[0].m(i10);
        for (int i11 = 1; i11 < this.f14732a; i11++) {
            int iM2 = this.f14733b[i11].m(i10);
            if (iM2 < iM) {
                iM = iM2;
            }
        }
        return iM;
    }

    public final d I(l lVar) {
        int i10;
        int i11;
        int i12;
        if (O(lVar.f14929e)) {
            i11 = this.f14732a - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.f14732a;
            i11 = 0;
            i12 = 1;
        }
        d dVar = null;
        if (lVar.f14929e == 1) {
            int startAfterPadding = this.f14734c.getStartAfterPadding();
            int i13 = Integer.MAX_VALUE;
            while (i11 != i10) {
                d dVar2 = this.f14733b[i11];
                int iJ = dVar2.j(startAfterPadding);
                if (iJ < i13) {
                    dVar = dVar2;
                    i13 = iJ;
                }
                i11 += i12;
            }
            return dVar;
        }
        int endAfterPadding = this.f14734c.getEndAfterPadding();
        int i14 = Integer.MIN_VALUE;
        while (i11 != i10) {
            d dVar3 = this.f14733b[i11];
            int iM = dVar3.m(endAfterPadding);
            if (iM > i14) {
                dVar = dVar3;
                i14 = iM;
            }
            i11 += i12;
        }
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f14740i
            if (r0 == 0) goto L9
            int r0 = r6.D()
            goto Ld
        L9:
            int r0 = r6.C()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1b
            if (r7 >= r8) goto L17
            int r2 = r8 + 1
        L15:
            r3 = r7
            goto L1e
        L17:
            int r2 = r7 + 1
            r3 = r8
            goto L1e
        L1b:
            int r2 = r7 + r8
            goto L15
        L1e:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r6.f14744m
            r4.e(r3)
            r4 = 1
            if (r9 == r4) goto L3d
            r5 = 2
            if (r9 == r5) goto L37
            if (r9 == r1) goto L2c
            goto L42
        L2c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f14744m
            r9.h(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r7 = r6.f14744m
            r7.g(r8, r4)
            goto L42
        L37:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f14744m
            r9.h(r7, r8)
            goto L42
        L3d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f14744m
            r9.g(r7, r8)
        L42:
            if (r2 > r0) goto L45
            goto L57
        L45:
            boolean r7 = r6.f14740i
            if (r7 == 0) goto L4e
            int r7 = r6.C()
            goto L52
        L4e:
            int r7 = r6.D()
        L52:
            if (r3 > r7) goto L57
            r6.requestLayout()
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.J(int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View K() {
        /*
            r12 = this;
            int r0 = r12.getChildCount()
            int r1 = r0 + (-1)
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f14732a
            r2.<init>(r3)
            int r3 = r12.f14732a
            r4 = 0
            r5 = 1
            r2.set(r4, r3, r5)
            int r3 = r12.f14736e
            r6 = -1
            if (r3 != r5) goto L21
            boolean r3 = r12.isLayoutRTL()
            if (r3 == 0) goto L21
            r3 = r5
            goto L22
        L21:
            r3 = r6
        L22:
            boolean r7 = r12.f14740i
            if (r7 == 0) goto L28
            r0 = r6
            goto L29
        L28:
            r1 = r4
        L29:
            if (r1 >= r0) goto L2c
            r6 = r5
        L2c:
            if (r1 == r0) goto La4
            android.view.View r7 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f14766e
            int r9 = r9.f14772e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L52
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f14766e
            boolean r9 = r12.n(r9)
            if (r9 == 0) goto L4b
            goto La1
        L4b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f14766e
            int r9 = r9.f14772e
            r2.clear(r9)
        L52:
            boolean r9 = r8.f14767f
            if (r9 == 0) goto L57
            goto La2
        L57:
            int r9 = r1 + r6
            if (r9 == r0) goto La2
            android.view.View r9 = r12.getChildAt(r9)
            boolean r10 = r12.f14740i
            if (r10 == 0) goto L75
            androidx.recyclerview.widget.q r10 = r12.f14734c
            int r10 = r10.getDecoratedEnd(r7)
            androidx.recyclerview.widget.q r11 = r12.f14734c
            int r11 = r11.getDecoratedEnd(r9)
            if (r10 >= r11) goto L72
            goto La1
        L72:
            if (r10 != r11) goto La2
            goto L86
        L75:
            androidx.recyclerview.widget.q r10 = r12.f14734c
            int r10 = r10.getDecoratedStart(r7)
            androidx.recyclerview.widget.q r11 = r12.f14734c
            int r11 = r11.getDecoratedStart(r9)
            if (r10 <= r11) goto L84
            goto La1
        L84:
            if (r10 != r11) goto La2
        L86:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r8 = r8.f14766e
            int r8 = r8.f14772e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r9.f14766e
            int r9 = r9.f14772e
            int r8 = r8 - r9
            if (r8 >= 0) goto L99
            r8 = r5
            goto L9a
        L99:
            r8 = r4
        L9a:
            if (r3 >= 0) goto L9e
            r9 = r5
            goto L9f
        L9e:
            r9 = r4
        L9f:
            if (r8 == r9) goto La2
        La1:
            return r7
        La2:
            int r1 = r1 + r6
            goto L2c
        La4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.K():android.view.View");
    }

    public final void M(View view, c cVar, boolean z10) {
        if (cVar.f14767f) {
            if (this.f14736e == 1) {
                L(view, this.f14749r, RecyclerView.o.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
                return;
            } else {
                L(view, RecyclerView.o.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.f14749r, z10);
                return;
            }
        }
        if (this.f14736e == 1) {
            L(view, RecyclerView.o.getChildMeasureSpec(this.f14737f, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.o.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
        } else {
            L(view, RecyclerView.o.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.o.getChildMeasureSpec(this.f14737f, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N(androidx.recyclerview.widget.RecyclerView.v r9, androidx.recyclerview.widget.RecyclerView.z r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.N(androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$z, boolean):void");
    }

    public final boolean O(int i10) {
        if (this.f14736e == 0) {
            return (i10 == -1) != this.f14740i;
        }
        return ((i10 == -1) == this.f14740i) == isLayoutRTL();
    }

    public void P(int i10, RecyclerView.z zVar) {
        int iC;
        int i11;
        if (i10 > 0) {
            iC = D();
            i11 = 1;
        } else {
            iC = C();
            i11 = -1;
        }
        this.f14738g.f14925a = true;
        b0(iC, zVar);
        W(i11);
        l lVar = this.f14738g;
        lVar.f14927c = iC + lVar.f14928d;
        lVar.f14926b = Math.abs(i10);
    }

    public final void Q(View view) {
        for (int i10 = this.f14732a - 1; i10 >= 0; i10--) {
            this.f14733b[i10].r(view);
        }
    }

    public final void R(RecyclerView.v vVar, l lVar) {
        if (!lVar.f14925a || lVar.f14933i) {
            return;
        }
        if (lVar.f14926b == 0) {
            if (lVar.f14929e == -1) {
                S(vVar, lVar.f14931g);
                return;
            } else {
                T(vVar, lVar.f14930f);
                return;
            }
        }
        if (lVar.f14929e != -1) {
            int iG = G(lVar.f14931g) - lVar.f14931g;
            T(vVar, iG < 0 ? lVar.f14930f : Math.min(iG, lVar.f14926b) + lVar.f14930f);
        } else {
            int i10 = lVar.f14930f;
            int iF = i10 - F(i10);
            S(vVar, iF < 0 ? lVar.f14931g : lVar.f14931g - Math.min(iF, lVar.f14926b));
        }
    }

    public final void S(RecyclerView.v vVar, int i10) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f14734c.getDecoratedStart(childAt) < i10 || this.f14734c.getTransformedStartWithDecoration(childAt) < i10) {
                return;
            }
            c cVar = (c) childAt.getLayoutParams();
            if (cVar.f14767f) {
                for (int i11 = 0; i11 < this.f14732a; i11++) {
                    if (this.f14733b[i11].f14768a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f14732a; i12++) {
                    this.f14733b[i12].p();
                }
            } else if (cVar.f14766e.f14768a.size() == 1) {
                return;
            } else {
                cVar.f14766e.p();
            }
            removeAndRecycleView(childAt, vVar);
        }
    }

    public final void T(RecyclerView.v vVar, int i10) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f14734c.getDecoratedEnd(childAt) > i10 || this.f14734c.getTransformedEndWithDecoration(childAt) > i10) {
                return;
            }
            c cVar = (c) childAt.getLayoutParams();
            if (cVar.f14767f) {
                for (int i11 = 0; i11 < this.f14732a; i11++) {
                    if (this.f14733b[i11].f14768a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f14732a; i12++) {
                    this.f14733b[i12].q();
                }
            } else if (cVar.f14766e.f14768a.size() == 1) {
                return;
            } else {
                cVar.f14766e.q();
            }
            removeAndRecycleView(childAt, vVar);
        }
    }

    public final void U() {
        if (this.f14735d.getMode() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            float decoratedMeasurement = this.f14735d.getDecoratedMeasurement(childAt);
            if (decoratedMeasurement >= fMax) {
                if (((c) childAt.getLayoutParams()).isFullSpan()) {
                    decoratedMeasurement = (decoratedMeasurement * 1.0f) / this.f14732a;
                }
                fMax = Math.max(fMax, decoratedMeasurement);
            }
        }
        int i11 = this.f14737f;
        int iRound = Math.round(fMax * this.f14732a);
        if (this.f14735d.getMode() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f14735d.getTotalSpace());
        }
        c0(iRound);
        if (this.f14737f == i11) {
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt2 = getChildAt(i12);
            c cVar = (c) childAt2.getLayoutParams();
            if (!cVar.f14767f) {
                if (isLayoutRTL() && this.f14736e == 1) {
                    int i13 = this.f14732a;
                    int i14 = cVar.f14766e.f14772e;
                    childAt2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f14737f) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = cVar.f14766e.f14772e;
                    int i16 = this.f14737f * i15;
                    int i17 = i15 * i11;
                    if (this.f14736e == 1) {
                        childAt2.offsetLeftAndRight(i16 - i17);
                    } else {
                        childAt2.offsetTopAndBottom(i16 - i17);
                    }
                }
            }
        }
    }

    public final void W(int i10) {
        l lVar = this.f14738g;
        lVar.f14929e = i10;
        lVar.f14928d = this.f14740i != (i10 == -1) ? -1 : 1;
    }

    public final void X(int i10, int i11) {
        for (int i12 = 0; i12 < this.f14732a; i12++) {
            if (!this.f14733b[i12].f14768a.isEmpty()) {
                d0(this.f14733b[i12], i10, i11);
            }
        }
    }

    public final boolean Y(RecyclerView.z zVar, b bVar) {
        bVar.f14759a = this.f14746o ? z(zVar.getItemCount()) : v(zVar.getItemCount());
        bVar.f14760b = Integer.MIN_VALUE;
        return true;
    }

    public boolean Z(RecyclerView.z zVar, b bVar) {
        int i10;
        if (!zVar.isPreLayout() && (i10 = this.f14742k) != -1) {
            if (i10 >= 0 && i10 < zVar.getItemCount()) {
                SavedState savedState = this.f14748q;
                if (savedState == null || savedState.mAnchorPosition == -1 || savedState.mSpanOffsetsSize < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.f14742k);
                    if (viewFindViewByPosition != null) {
                        bVar.f14759a = this.f14740i ? D() : C();
                        if (this.f14743l != Integer.MIN_VALUE) {
                            if (bVar.f14761c) {
                                bVar.f14760b = (this.f14734c.getEndAfterPadding() - this.f14743l) - this.f14734c.getDecoratedEnd(viewFindViewByPosition);
                            } else {
                                bVar.f14760b = (this.f14734c.getStartAfterPadding() + this.f14743l) - this.f14734c.getDecoratedStart(viewFindViewByPosition);
                            }
                            return true;
                        }
                        if (this.f14734c.getDecoratedMeasurement(viewFindViewByPosition) > this.f14734c.getTotalSpace()) {
                            bVar.f14760b = bVar.f14761c ? this.f14734c.getEndAfterPadding() : this.f14734c.getStartAfterPadding();
                            return true;
                        }
                        int decoratedStart = this.f14734c.getDecoratedStart(viewFindViewByPosition) - this.f14734c.getStartAfterPadding();
                        if (decoratedStart < 0) {
                            bVar.f14760b = -decoratedStart;
                            return true;
                        }
                        int endAfterPadding = this.f14734c.getEndAfterPadding() - this.f14734c.getDecoratedEnd(viewFindViewByPosition);
                        if (endAfterPadding < 0) {
                            bVar.f14760b = endAfterPadding;
                            return true;
                        }
                        bVar.f14760b = Integer.MIN_VALUE;
                    } else {
                        int i11 = this.f14742k;
                        bVar.f14759a = i11;
                        int i12 = this.f14743l;
                        if (i12 == Integer.MIN_VALUE) {
                            bVar.f14761c = l(i11) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i12);
                        }
                        bVar.f14762d = true;
                    }
                } else {
                    bVar.f14760b = Integer.MIN_VALUE;
                    bVar.f14759a = this.f14742k;
                }
                return true;
            }
            this.f14742k = -1;
            this.f14743l = Integer.MIN_VALUE;
        }
        return false;
    }

    public void a0(RecyclerView.z zVar, b bVar) {
        if (Z(zVar, bVar) || Y(zVar, bVar)) {
            return;
        }
        bVar.a();
        bVar.f14759a = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f14748q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public final void b0(int i10, RecyclerView.z zVar) {
        int totalSpace;
        int totalSpace2;
        int targetScrollPosition;
        l lVar = this.f14738g;
        boolean z10 = false;
        lVar.f14926b = 0;
        lVar.f14927c = i10;
        if (!isSmoothScrolling() || (targetScrollPosition = zVar.getTargetScrollPosition()) == -1) {
            totalSpace = 0;
            totalSpace2 = 0;
        } else {
            if (this.f14740i == (targetScrollPosition < i10)) {
                totalSpace = this.f14734c.getTotalSpace();
                totalSpace2 = 0;
            } else {
                totalSpace2 = this.f14734c.getTotalSpace();
                totalSpace = 0;
            }
        }
        if (getClipToPadding()) {
            this.f14738g.f14930f = this.f14734c.getStartAfterPadding() - totalSpace2;
            this.f14738g.f14931g = this.f14734c.getEndAfterPadding() + totalSpace;
        } else {
            this.f14738g.f14931g = this.f14734c.getEnd() + totalSpace;
            this.f14738g.f14930f = -totalSpace2;
        }
        l lVar2 = this.f14738g;
        lVar2.f14932h = false;
        lVar2.f14925a = true;
        if (this.f14734c.getMode() == 0 && this.f14734c.getEnd() == 0) {
            z10 = true;
        }
        lVar2.f14933i = z10;
    }

    public void c0(int i10) {
        this.f14737f = i10 / this.f14732a;
        this.f14749r = View.MeasureSpec.makeMeasureSpec(i10, this.f14735d.getMode());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean canScrollHorizontally() {
        return this.f14736e == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean canScrollVertically() {
        return this.f14736e == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean checkLayoutParams(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void collectAdjacentPrefetchPositions(int i10, int i11, RecyclerView.z zVar, RecyclerView.o.c cVar) {
        int iJ;
        int iM;
        if (this.f14736e != 0) {
            i10 = i11;
        }
        if (getChildCount() == 0 || i10 == 0) {
            return;
        }
        P(i10, zVar);
        int[] iArr = this.f14754w;
        if (iArr == null || iArr.length < this.f14732a) {
            this.f14754w = new int[this.f14732a];
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f14732a; i13++) {
            l lVar = this.f14738g;
            if (lVar.f14928d == -1) {
                iJ = lVar.f14930f;
                iM = this.f14733b[i13].m(iJ);
            } else {
                iJ = this.f14733b[i13].j(lVar.f14931g);
                iM = this.f14738g.f14931g;
            }
            int i14 = iJ - iM;
            if (i14 >= 0) {
                this.f14754w[i12] = i14;
                i12++;
            }
        }
        Arrays.sort(this.f14754w, 0, i12);
        for (int i15 = 0; i15 < i12 && this.f14738g.a(zVar); i15++) {
            cVar.addPosition(this.f14738g.f14927c, this.f14754w[i15]);
            l lVar2 = this.f14738g;
            lVar2.f14927c += lVar2.f14928d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollExtent(RecyclerView.z zVar) {
        return o(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollOffset(RecyclerView.z zVar) {
        return p(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollRange(RecyclerView.z zVar) {
        return q(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y.b
    public PointF computeScrollVectorForPosition(int i10) {
        int iL = l(i10);
        PointF pointF = new PointF();
        if (iL == 0) {
            return null;
        }
        if (this.f14736e == 0) {
            pointF.x = iL;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iL;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollExtent(RecyclerView.z zVar) {
        return o(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollOffset(RecyclerView.z zVar) {
        return p(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollRange(RecyclerView.z zVar) {
        return q(zVar);
    }

    public final void d0(d dVar, int i10, int i11) {
        int deletedSize = dVar.getDeletedSize();
        if (i10 == -1) {
            if (dVar.l() + deletedSize <= i11) {
                this.f14741j.set(dVar.f14772e, false);
            }
        } else if (dVar.i() - deletedSize >= i11) {
            this.f14741j.set(dVar.f14772e, false);
        }
    }

    public final int e0(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    public int[] findFirstCompletelyVisibleItemPositions(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f14732a];
        } else if (iArr.length < this.f14732a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f14732a + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f14732a; i10++) {
            iArr[i10] = this.f14733b[i10].findFirstCompletelyVisibleItemPosition();
        }
        return iArr;
    }

    public int[] findFirstVisibleItemPositions(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f14732a];
        } else if (iArr.length < this.f14732a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f14732a + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f14732a; i10++) {
            iArr[i10] = this.f14733b[i10].findFirstVisibleItemPosition();
        }
        return iArr;
    }

    public int[] findLastCompletelyVisibleItemPositions(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f14732a];
        } else if (iArr.length < this.f14732a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f14732a + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f14732a; i10++) {
            iArr[i10] = this.f14733b[i10].findLastCompletelyVisibleItemPosition();
        }
        return iArr;
    }

    public int[] findLastVisibleItemPositions(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f14732a];
        } else if (iArr.length < this.f14732a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f14732a + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f14732a; i10++) {
            iArr[i10] = this.f14733b[i10].findLastVisibleItemPosition();
        }
        return iArr;
    }

    public final void g(View view) {
        for (int i10 = this.f14732a - 1; i10 >= 0; i10--) {
            this.f14733b[i10].a(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateDefaultLayoutParams() {
        return this.f14736e == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    public int getGapStrategy() {
        return this.f14745n;
    }

    public int getOrientation() {
        return this.f14736e;
    }

    public boolean getReverseLayout() {
        return this.f14739h;
    }

    public int getSpanCount() {
        return this.f14732a;
    }

    public final void h(b bVar) {
        SavedState savedState = this.f14748q;
        int i10 = savedState.mSpanOffsetsSize;
        if (i10 > 0) {
            if (i10 == this.f14732a) {
                for (int i11 = 0; i11 < this.f14732a; i11++) {
                    this.f14733b[i11].e();
                    SavedState savedState2 = this.f14748q;
                    int endAfterPadding = savedState2.mSpanOffsets[i11];
                    if (endAfterPadding != Integer.MIN_VALUE) {
                        endAfterPadding += savedState2.mAnchorLayoutFromEnd ? this.f14734c.getEndAfterPadding() : this.f14734c.getStartAfterPadding();
                    }
                    this.f14733b[i11].s(endAfterPadding);
                }
            } else {
                savedState.invalidateSpanInfo();
                SavedState savedState3 = this.f14748q;
                savedState3.mAnchorPosition = savedState3.mVisibleAnchorPosition;
            }
        }
        SavedState savedState4 = this.f14748q;
        this.f14747p = savedState4.mLastLayoutRTL;
        setReverseLayout(savedState4.mReverseLayout);
        V();
        SavedState savedState5 = this.f14748q;
        int i12 = savedState5.mAnchorPosition;
        if (i12 != -1) {
            this.f14742k = i12;
            bVar.f14761c = savedState5.mAnchorLayoutFromEnd;
        } else {
            bVar.f14761c = this.f14740i;
        }
        if (savedState5.mSpanLookupSize > 1) {
            LazySpanLookup lazySpanLookup = this.f14744m;
            lazySpanLookup.f14756a = savedState5.mSpanLookup;
            lazySpanLookup.f14757b = savedState5.mFullSpanItems;
        }
    }

    public boolean i() {
        int iJ = this.f14733b[0].j(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f14732a; i10++) {
            if (this.f14733b[i10].j(Integer.MIN_VALUE) != iJ) {
                return false;
            }
        }
        return true;
    }

    public void invalidateSpanAssignments() {
        this.f14744m.a();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean isAutoMeasureEnabled() {
        return this.f14745n != 0;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean j() {
        int iM = this.f14733b[0].m(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f14732a; i10++) {
            if (this.f14733b[i10].m(Integer.MIN_VALUE) != iM) {
                return false;
            }
        }
        return true;
    }

    public final void k(View view, c cVar, l lVar) {
        if (lVar.f14929e == 1) {
            if (cVar.f14767f) {
                g(view);
                return;
            } else {
                cVar.f14766e.a(view);
                return;
            }
        }
        if (cVar.f14767f) {
            Q(view);
        } else {
            cVar.f14766e.r(view);
        }
    }

    public final int l(int i10) {
        if (getChildCount() == 0) {
            return this.f14740i ? 1 : -1;
        }
        return (i10 < C()) != this.f14740i ? -1 : 1;
    }

    public boolean m() {
        int iC;
        int iD;
        if (getChildCount() == 0 || this.f14745n == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f14740i) {
            iC = D();
            iD = C();
        } else {
            iC = C();
            iD = D();
        }
        if (iC == 0 && K() != null) {
            this.f14744m.a();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.f14752u) {
            return false;
        }
        int i10 = this.f14740i ? -1 : 1;
        int i11 = iD + 1;
        LazySpanLookup.FullSpanItem firstFullSpanItemInRange = this.f14744m.getFirstFullSpanItemInRange(iC, i11, i10, true);
        if (firstFullSpanItemInRange == null) {
            this.f14752u = false;
            this.f14744m.c(i11);
            return false;
        }
        LazySpanLookup.FullSpanItem firstFullSpanItemInRange2 = this.f14744m.getFirstFullSpanItemInRange(iC, firstFullSpanItemInRange.mPosition, i10 * (-1), true);
        if (firstFullSpanItemInRange2 == null) {
            this.f14744m.c(firstFullSpanItemInRange.mPosition);
        } else {
            this.f14744m.c(firstFullSpanItemInRange2.mPosition + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    public final boolean n(d dVar) {
        boolean z10;
        if (!this.f14740i) {
            if (dVar.l() > this.f14734c.getStartAfterPadding()) {
                z10 = dVar.k((View) dVar.f14768a.get(0)).f14767f;
                return !z10;
            }
            return false;
        }
        if (dVar.i() < this.f14734c.getEndAfterPadding()) {
            z10 = dVar.k((View) dVar.f14768a.get(r0.size() - 1)).f14767f;
            return !z10;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void offsetChildrenHorizontal(int i10) {
        super.offsetChildrenHorizontal(i10);
        for (int i11 = 0; i11 < this.f14732a; i11++) {
            this.f14733b[i11].o(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void offsetChildrenVertical(int i10) {
        super.offsetChildrenVertical(i10);
        for (int i11 = 0; i11 < this.f14732a; i11++) {
            this.f14733b[i11].o(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        this.f14744m.a();
        for (int i10 = 0; i10 < this.f14732a; i10++) {
            this.f14733b[i10].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.onDetachedFromWindow(recyclerView, vVar);
        removeCallbacks(this.f14755x);
        for (int i10 = 0; i10 < this.f14732a; i10++) {
            this.f14733b[i10].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View onFocusSearchFailed(View view, int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        View viewFindContainingItemView;
        View focusableViewAfter;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        V();
        int iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10);
        if (iConvertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewFindContainingItemView.getLayoutParams();
        boolean z10 = cVar.f14767f;
        d dVar = cVar.f14766e;
        int iD = iConvertFocusDirectionToLayoutDirection == 1 ? D() : C();
        b0(iD, zVar);
        W(iConvertFocusDirectionToLayoutDirection);
        l lVar = this.f14738g;
        lVar.f14927c = lVar.f14928d + iD;
        lVar.f14926b = (int) (this.f14734c.getTotalSpace() * 0.33333334f);
        l lVar2 = this.f14738g;
        lVar2.f14932h = true;
        lVar2.f14925a = false;
        u(vVar, lVar2, zVar);
        this.f14746o = this.f14740i;
        if (!z10 && (focusableViewAfter = dVar.getFocusableViewAfter(iD, iConvertFocusDirectionToLayoutDirection)) != null && focusableViewAfter != viewFindContainingItemView) {
            return focusableViewAfter;
        }
        if (O(iConvertFocusDirectionToLayoutDirection)) {
            for (int i11 = this.f14732a - 1; i11 >= 0; i11--) {
                View focusableViewAfter2 = this.f14733b[i11].getFocusableViewAfter(iD, iConvertFocusDirectionToLayoutDirection);
                if (focusableViewAfter2 != null && focusableViewAfter2 != viewFindContainingItemView) {
                    return focusableViewAfter2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f14732a; i12++) {
                View focusableViewAfter3 = this.f14733b[i12].getFocusableViewAfter(iD, iConvertFocusDirectionToLayoutDirection);
                if (focusableViewAfter3 != null && focusableViewAfter3 != viewFindContainingItemView) {
                    return focusableViewAfter3;
                }
            }
        }
        boolean z11 = (this.f14739h ^ true) == (iConvertFocusDirectionToLayoutDirection == -1);
        if (!z10) {
            View viewFindViewByPosition = findViewByPosition(z11 ? dVar.findFirstPartiallyVisibleItemPosition() : dVar.findLastPartiallyVisibleItemPosition());
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (O(iConvertFocusDirectionToLayoutDirection)) {
            for (int i13 = this.f14732a - 1; i13 >= 0; i13--) {
                if (i13 != dVar.f14772e) {
                    View viewFindViewByPosition2 = findViewByPosition(z11 ? this.f14733b[i13].findFirstPartiallyVisibleItemPosition() : this.f14733b[i13].findLastPartiallyVisibleItemPosition());
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f14732a; i14++) {
                View viewFindViewByPosition3 = findViewByPosition(z11 ? this.f14733b[i14].findFirstPartiallyVisibleItemPosition() : this.f14733b[i14].findLastPartiallyVisibleItemPosition());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewX = x(false);
            View viewW = w(false);
            if (viewX == null || viewW == null) {
                return;
            }
            int position = getPosition(viewX);
            int position2 = getPosition(viewW);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        J(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f14744m.a();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        J(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        J(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        J(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutChildren(RecyclerView.v vVar, RecyclerView.z zVar) {
        N(vVar, zVar, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutCompleted(RecyclerView.z zVar) {
        super.onLayoutCompleted(zVar);
        this.f14742k = -1;
        this.f14743l = Integer.MIN_VALUE;
        this.f14748q = null;
        this.f14751t.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f14748q = savedState;
            if (this.f14742k != -1) {
                savedState.invalidateAnchorPositionInfo();
                this.f14748q.invalidateSpanInfo();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable onSaveInstanceState() {
        int iM;
        int startAfterPadding;
        int[] iArr;
        if (this.f14748q != null) {
            return new SavedState(this.f14748q);
        }
        SavedState savedState = new SavedState();
        savedState.mReverseLayout = this.f14739h;
        savedState.mAnchorLayoutFromEnd = this.f14746o;
        savedState.mLastLayoutRTL = this.f14747p;
        LazySpanLookup lazySpanLookup = this.f14744m;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f14756a) == null) {
            savedState.mSpanLookupSize = 0;
        } else {
            savedState.mSpanLookup = iArr;
            savedState.mSpanLookupSize = iArr.length;
            savedState.mFullSpanItems = lazySpanLookup.f14757b;
        }
        if (getChildCount() <= 0) {
            savedState.mAnchorPosition = -1;
            savedState.mVisibleAnchorPosition = -1;
            savedState.mSpanOffsetsSize = 0;
            return savedState;
        }
        savedState.mAnchorPosition = this.f14746o ? D() : C();
        savedState.mVisibleAnchorPosition = y();
        int i10 = this.f14732a;
        savedState.mSpanOffsetsSize = i10;
        savedState.mSpanOffsets = new int[i10];
        for (int i11 = 0; i11 < this.f14732a; i11++) {
            if (this.f14746o) {
                iM = this.f14733b[i11].j(Integer.MIN_VALUE);
                if (iM != Integer.MIN_VALUE) {
                    startAfterPadding = this.f14734c.getEndAfterPadding();
                    iM -= startAfterPadding;
                }
            } else {
                iM = this.f14733b[i11].m(Integer.MIN_VALUE);
                if (iM != Integer.MIN_VALUE) {
                    startAfterPadding = this.f14734c.getStartAfterPadding();
                    iM -= startAfterPadding;
                }
            }
            savedState.mSpanOffsets[i11] = iM;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onScrollStateChanged(int i10) {
        if (i10 == 0) {
            m();
        }
    }

    public final LazySpanLookup.FullSpanItem r(int i10) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.mGapPerSpan = new int[this.f14732a];
        for (int i11 = 0; i11 < this.f14732a; i11++) {
            fullSpanItem.mGapPerSpan[i11] = i10 - this.f14733b[i11].j(i10);
        }
        return fullSpanItem;
    }

    public final LazySpanLookup.FullSpanItem s(int i10) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.mGapPerSpan = new int[this.f14732a];
        for (int i11 = 0; i11 < this.f14732a; i11++) {
            fullSpanItem.mGapPerSpan[i11] = this.f14733b[i11].m(i10) - i10;
        }
        return fullSpanItem;
    }

    public int scrollBy(int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        P(i10, zVar);
        int iU = u(vVar, this.f14738g, zVar);
        if (this.f14738g.f14926b >= iU) {
            i10 = i10 < 0 ? -iU : iU;
        }
        this.f14734c.offsetChildren(-i10);
        this.f14746o = this.f14740i;
        l lVar = this.f14738g;
        lVar.f14926b = 0;
        R(vVar, lVar);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int scrollHorizontallyBy(int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        return scrollBy(i10, vVar, zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void scrollToPosition(int i10) {
        SavedState savedState = this.f14748q;
        if (savedState != null && savedState.mAnchorPosition != i10) {
            savedState.invalidateAnchorPositionInfo();
        }
        this.f14742k = i10;
        this.f14743l = Integer.MIN_VALUE;
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i10, int i11) {
        SavedState savedState = this.f14748q;
        if (savedState != null) {
            savedState.invalidateAnchorPositionInfo();
        }
        this.f14742k = i10;
        this.f14743l = i11;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int scrollVerticallyBy(int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        return scrollBy(i10, vVar, zVar);
    }

    public void setGapStrategy(int i10) {
        assertNotInLayoutOrScroll(null);
        if (i10 == this.f14745n) {
            return;
        }
        if (i10 != 0 && i10 != 2) {
            throw new IllegalArgumentException("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
        }
        this.f14745n = i10;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f14736e == 1) {
            iChooseSize2 = RecyclerView.o.chooseSize(i11, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.o.chooseSize(i10, (this.f14737f * this.f14732a) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.o.chooseSize(i10, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.o.chooseSize(i11, (this.f14737f * this.f14732a) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i10 == this.f14736e) {
            return;
        }
        this.f14736e = i10;
        q qVar = this.f14734c;
        this.f14734c = this.f14735d;
        this.f14735d = qVar;
        requestLayout();
    }

    public void setReverseLayout(boolean z10) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.f14748q;
        if (savedState != null && savedState.mReverseLayout != z10) {
            savedState.mReverseLayout = z10;
        }
        this.f14739h = z10;
        requestLayout();
    }

    public void setSpanCount(int i10) {
        assertNotInLayoutOrScroll(null);
        if (i10 != this.f14732a) {
            invalidateSpanAssignments();
            this.f14732a = i10;
            this.f14741j = new BitSet(this.f14732a);
            this.f14733b = new d[this.f14732a];
            for (int i11 = 0; i11 < this.f14732a; i11++) {
                this.f14733b[i11] = new d(i11);
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.z zVar, int i10) {
        m mVar = new m(recyclerView.getContext());
        mVar.setTargetPosition(i10);
        startSmoothScroll(mVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean supportsPredictiveItemAnimations() {
        return this.f14748q == null;
    }

    public final void t() {
        this.f14734c = q.createOrientationHelper(this, this.f14736e);
        this.f14735d = q.createOrientationHelper(this, 1 - this.f14736e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$o, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public final int u(RecyclerView.v vVar, l lVar, RecyclerView.z zVar) {
        d dVarI;
        int iH;
        int decoratedMeasurement;
        int startAfterPadding;
        int decoratedMeasurement2;
        ?? r02;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r82 = 0;
        staggeredGridLayoutManager.f14741j.set(0, staggeredGridLayoutManager.f14732a, true);
        int i10 = staggeredGridLayoutManager.f14738g.f14933i ? lVar.f14929e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : lVar.f14929e == 1 ? lVar.f14931g + lVar.f14926b : lVar.f14930f - lVar.f14926b;
        staggeredGridLayoutManager.X(lVar.f14929e, i10);
        int endAfterPadding = staggeredGridLayoutManager.f14740i ? staggeredGridLayoutManager.f14734c.getEndAfterPadding() : staggeredGridLayoutManager.f14734c.getStartAfterPadding();
        boolean z10 = false;
        ?? r03 = staggeredGridLayoutManager;
        while (lVar.a(zVar) && (r03.f14738g.f14933i || !r03.f14741j.isEmpty())) {
            View viewB = lVar.b(vVar);
            c cVar = (c) viewB.getLayoutParams();
            int viewLayoutPosition = cVar.getViewLayoutPosition();
            int iD = r03.f14744m.d(viewLayoutPosition);
            ?? r52 = iD == -1 ? 1 : r82;
            if (r52 != 0) {
                dVarI = cVar.f14767f ? r03.f14733b[r82] : r03.I(lVar);
                r03.f14744m.k(viewLayoutPosition, dVarI);
            } else {
                dVarI = r03.f14733b[iD];
            }
            d dVar = dVarI;
            cVar.f14766e = dVar;
            if (lVar.f14929e == 1) {
                r03.addView(viewB);
            } else {
                r03.addView(viewB, r82);
            }
            r03.M(viewB, cVar, r82);
            if (lVar.f14929e == 1) {
                decoratedMeasurement = cVar.f14767f ? r03.E(endAfterPadding) : dVar.j(endAfterPadding);
                iH = r03.f14734c.getDecoratedMeasurement(viewB) + decoratedMeasurement;
                if (r52 != 0 && cVar.f14767f) {
                    LazySpanLookup.FullSpanItem fullSpanItemR = r03.r(decoratedMeasurement);
                    fullSpanItemR.mGapDir = -1;
                    fullSpanItemR.mPosition = viewLayoutPosition;
                    r03.f14744m.addFullSpanItem(fullSpanItemR);
                }
            } else {
                iH = cVar.f14767f ? r03.H(endAfterPadding) : dVar.m(endAfterPadding);
                decoratedMeasurement = iH - r03.f14734c.getDecoratedMeasurement(viewB);
                if (r52 != 0 && cVar.f14767f) {
                    LazySpanLookup.FullSpanItem fullSpanItemS = r03.s(iH);
                    fullSpanItemS.mGapDir = 1;
                    fullSpanItemS.mPosition = viewLayoutPosition;
                    r03.f14744m.addFullSpanItem(fullSpanItemS);
                }
            }
            if (cVar.f14767f && lVar.f14928d == -1) {
                if (r52 != 0) {
                    r03.f14752u = true;
                } else {
                    if (!(lVar.f14929e == 1 ? r03.i() : r03.j())) {
                        LazySpanLookup.FullSpanItem fullSpanItem = r03.f14744m.getFullSpanItem(viewLayoutPosition);
                        if (fullSpanItem != null) {
                            fullSpanItem.mHasUnwantedGapAfter = true;
                        }
                        r03.f14752u = true;
                    }
                }
            }
            r03.k(viewB, cVar, lVar);
            if (r03.isLayoutRTL() && r03.f14736e == 1) {
                decoratedMeasurement2 = cVar.f14767f ? r03.f14735d.getEndAfterPadding() : r03.f14735d.getEndAfterPadding() - (((r03.f14732a - 1) - dVar.f14772e) * r03.f14737f);
                startAfterPadding = decoratedMeasurement2 - r03.f14735d.getDecoratedMeasurement(viewB);
            } else {
                startAfterPadding = cVar.f14767f ? r03.f14735d.getStartAfterPadding() : (dVar.f14772e * r03.f14737f) + r03.f14735d.getStartAfterPadding();
                decoratedMeasurement2 = r03.f14735d.getDecoratedMeasurement(viewB) + startAfterPadding;
            }
            int i11 = decoratedMeasurement2;
            int i12 = startAfterPadding;
            if (r03.f14736e == 1) {
                r03.layoutDecoratedWithMargins(viewB, i12, decoratedMeasurement, i11, iH);
                r02 = this;
            } else {
                r03.layoutDecoratedWithMargins(viewB, decoratedMeasurement, i12, iH, i11);
                r02 = r03;
            }
            if (cVar.f14767f) {
                r02.X(r02.f14738g.f14929e, i10);
            } else {
                r02.d0(dVar, r02.f14738g.f14929e, i10);
            }
            r02.R(vVar, r02.f14738g);
            if (r02.f14738g.f14932h && viewB.hasFocusable()) {
                if (cVar.f14767f) {
                    r02.f14741j.clear();
                } else {
                    r02.f14741j.set(dVar.f14772e, false);
                }
            }
            z10 = true;
            r82 = 0;
            r03 = r02;
        }
        if (!z10) {
            r03.R(vVar, r03.f14738g);
        }
        int startAfterPadding2 = r03.f14738g.f14929e == -1 ? r03.f14734c.getStartAfterPadding() - r03.H(r03.f14734c.getStartAfterPadding()) : r03.E(r03.f14734c.getEndAfterPadding()) - r03.f14734c.getEndAfterPadding();
        if (startAfterPadding2 > 0) {
            return Math.min(lVar.f14926b, startAfterPadding2);
        }
        return 0;
    }

    public final int v(int i10) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            int position = getPosition(getChildAt(i11));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    public View w(boolean z10) {
        int startAfterPadding = this.f14734c.getStartAfterPadding();
        int endAfterPadding = this.f14734c.getEndAfterPadding();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int decoratedStart = this.f14734c.getDecoratedStart(childAt);
            int decoratedEnd = this.f14734c.getDecoratedEnd(childAt);
            if (decoratedEnd > startAfterPadding && decoratedStart < endAfterPadding) {
                if (decoratedEnd <= endAfterPadding || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public View x(boolean z10) {
        int startAfterPadding = this.f14734c.getStartAfterPadding();
        int endAfterPadding = this.f14734c.getEndAfterPadding();
        int childCount = getChildCount();
        View view = null;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int decoratedStart = this.f14734c.getDecoratedStart(childAt);
            if (this.f14734c.getDecoratedEnd(childAt) > startAfterPadding && decoratedStart < endAfterPadding) {
                if (decoratedStart >= startAfterPadding || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public int y() {
        View viewW = this.f14740i ? w(true) : x(true);
        if (viewW == null) {
            return -1;
        }
        return getPosition(viewW);
    }

    public final int z(int i10) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public static class LazySpanLookup {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f14756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f14757b;

        public void a() {
            int[] iArr = this.f14756a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f14757b = null;
        }

        public void addFullSpanItem(FullSpanItem fullSpanItem) {
            if (this.f14757b == null) {
                this.f14757b = new ArrayList();
            }
            int size = this.f14757b.size();
            for (int i10 = 0; i10 < size; i10++) {
                FullSpanItem fullSpanItem2 = (FullSpanItem) this.f14757b.get(i10);
                if (fullSpanItem2.mPosition == fullSpanItem.mPosition) {
                    this.f14757b.remove(i10);
                }
                if (fullSpanItem2.mPosition >= fullSpanItem.mPosition) {
                    this.f14757b.add(i10, fullSpanItem);
                    return;
                }
            }
            this.f14757b.add(fullSpanItem);
        }

        public void b(int i10) {
            int[] iArr = this.f14756a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f14756a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[l(i10)];
                this.f14756a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f14756a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public int c(int i10) {
            List list = this.f14757b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((FullSpanItem) this.f14757b.get(size)).mPosition >= i10) {
                        this.f14757b.remove(size);
                    }
                }
            }
            return e(i10);
        }

        public int d(int i10) {
            int[] iArr = this.f14756a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        public int e(int i10) {
            int[] iArr = this.f14756a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int iF = f(i10);
            if (iF == -1) {
                int[] iArr2 = this.f14756a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f14756a.length;
            }
            int iMin = Math.min(iF + 1, this.f14756a.length);
            Arrays.fill(this.f14756a, i10, iMin, -1);
            return iMin;
        }

        public final int f(int i10) {
            if (this.f14757b == null) {
                return -1;
            }
            FullSpanItem fullSpanItem = getFullSpanItem(i10);
            if (fullSpanItem != null) {
                this.f14757b.remove(fullSpanItem);
            }
            int size = this.f14757b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (((FullSpanItem) this.f14757b.get(i11)).mPosition >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem2 = (FullSpanItem) this.f14757b.get(i11);
            this.f14757b.remove(i11);
            return fullSpanItem2.mPosition;
        }

        public void g(int i10, int i11) {
            int[] iArr = this.f14756a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            b(i12);
            int[] iArr2 = this.f14756a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f14756a, i10, i12, -1);
            i(i10, i11);
        }

        public FullSpanItem getFirstFullSpanItemInRange(int i10, int i11, int i12, boolean z10) {
            List list = this.f14757b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f14757b.get(i13);
                int i14 = fullSpanItem.mPosition;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || fullSpanItem.mGapDir == i12 || (z10 && fullSpanItem.mHasUnwantedGapAfter))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public FullSpanItem getFullSpanItem(int i10) {
            List list = this.f14757b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f14757b.get(size);
                if (fullSpanItem.mPosition == i10) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public void h(int i10, int i11) {
            int[] iArr = this.f14756a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            b(i12);
            int[] iArr2 = this.f14756a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f14756a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            j(i10, i11);
        }

        public final void i(int i10, int i11) {
            List list = this.f14757b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f14757b.get(size);
                int i12 = fullSpanItem.mPosition;
                if (i12 >= i10) {
                    fullSpanItem.mPosition = i12 + i11;
                }
            }
        }

        public final void j(int i10, int i11) {
            List list = this.f14757b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f14757b.get(size);
                int i13 = fullSpanItem.mPosition;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f14757b.remove(size);
                    } else {
                        fullSpanItem.mPosition = i13 - i11;
                    }
                }
            }
        }

        public void k(int i10, d dVar) {
            b(i10);
            this.f14756a[i10] = dVar.f14772e;
        }

        public int l(int i10) {
            int length = this.f14756a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        @SuppressLint({"BanParcelableUsage"})
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new a();
            int mGapDir;
            int[] mGapPerSpan;
            boolean mHasUnwantedGapAfter;
            int mPosition;

            public class a implements Parcelable.Creator {
                @Override // android.os.Parcelable.Creator
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public FullSpanItem[] newArray(int i10) {
                    return new FullSpanItem[i10];
                }
            }

            public FullSpanItem(Parcel parcel) {
                this.mPosition = parcel.readInt();
                this.mGapDir = parcel.readInt();
                this.mHasUnwantedGapAfter = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.mGapPerSpan = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public int getGapForSpan(int i10) {
                int[] iArr = this.mGapPerSpan;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.mPosition + ", mGapDir=" + this.mGapDir + ", mHasUnwantedGapAfter=" + this.mHasUnwantedGapAfter + ", mGapPerSpan=" + Arrays.toString(this.mGapPerSpan) + kotlinx.serialization.json.internal.b.END_OBJ;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.mPosition);
                parcel.writeInt(this.mGapDir);
                parcel.writeInt(this.mHasUnwantedGapAfter ? 1 : 0);
                int[] iArr = this.mGapPerSpan;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.mGapPerSpan);
                }
            }

            public FullSpanItem() {
            }
        }
    }

    public StaggeredGridLayoutManager(int i10, int i11) {
        this.f14736e = i11;
        setSpanCount(i10);
        this.f14738g = new l();
        t();
    }
}
