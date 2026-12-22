package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f12732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f12733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f12734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f12736e;

    public r0(@NonNull View view) {
        this.f12734c = view;
    }

    public final boolean a(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent viewParentB;
        int i15;
        int i16;
        int[] iArr3;
        if (!isNestedScrollingEnabled() || (viewParentB = b(i14)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f12734c.getLocationInWindow(iArr);
            i15 = iArr[0];
            i16 = iArr[1];
        } else {
            i15 = 0;
            i16 = 0;
        }
        if (iArr2 == null) {
            int[] iArrC = c();
            iArrC[0] = 0;
            iArrC[1] = 0;
            iArr3 = iArrC;
        } else {
            iArr3 = iArr2;
        }
        x1.onNestedScroll(viewParentB, this.f12734c, i10, i11, i12, i13, i14, iArr3);
        if (iArr != null) {
            this.f12734c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i15;
            iArr[1] = iArr[1] - i16;
        }
        return true;
    }

    public final ViewParent b(int i10) {
        if (i10 == 0) {
            return this.f12732a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f12733b;
    }

    public final int[] c() {
        if (this.f12736e == null) {
            this.f12736e = new int[2];
        }
        return this.f12736e;
    }

    public final void d(int i10, ViewParent viewParent) {
        if (i10 == 0) {
            this.f12732a = viewParent;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f12733b = viewParent;
        }
    }

    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        ViewParent viewParentB;
        if (!isNestedScrollingEnabled() || (viewParentB = b(0)) == null) {
            return false;
        }
        return x1.onNestedFling(viewParentB, this.f12734c, f10, f11, z10);
    }

    public boolean dispatchNestedPreFling(float f10, float f11) {
        ViewParent viewParentB;
        if (!isNestedScrollingEnabled() || (viewParentB = b(0)) == null) {
            return false;
        }
        return x1.onNestedPreFling(viewParentB, this.f12734c, f10, f11);
    }

    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i10, i11, iArr, iArr2, 0);
    }

    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return a(i10, i11, i12, i13, iArr, 0, null);
    }

    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    public boolean isNestedScrollingEnabled() {
        return this.f12735d;
    }

    public void onDetachedFromWindow() {
        q1.stopNestedScroll(this.f12734c);
    }

    public void onStopNestedScroll(@NonNull View view) {
        q1.stopNestedScroll(this.f12734c);
    }

    public void setNestedScrollingEnabled(boolean z10) {
        if (this.f12735d) {
            q1.stopNestedScroll(this.f12734c);
        }
        this.f12735d = z10;
    }

    public boolean startNestedScroll(int i10) {
        return startNestedScroll(i10, 0);
    }

    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        ViewParent viewParentB;
        int i13;
        int i14;
        if (!isNestedScrollingEnabled() || (viewParentB = b(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f12734c.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            iArr = c();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        x1.onNestedPreScroll(viewParentB, this.f12734c, i10, i11, iArr3, i12);
        if (iArr2 != null) {
            this.f12734c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        return a(i10, i11, i12, i13, iArr, i14, null);
    }

    public boolean hasNestedScrollingParent(int i10) {
        return b(i10) != null;
    }

    public boolean startNestedScroll(int i10, int i11) {
        if (hasNestedScrollingParent(i11)) {
            return true;
        }
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        View view = this.f12734c;
        for (ViewParent parent = this.f12734c.getParent(); parent != null; parent = parent.getParent()) {
            if (x1.onStartNestedScroll(parent, view, this.f12734c, i10, i11)) {
                d(i11, parent);
                x1.onNestedScrollAccepted(parent, view, this.f12734c, i10, i11);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void stopNestedScroll(int i10) {
        ViewParent viewParentB = b(i10);
        if (viewParentB != null) {
            x1.onStopNestedScroll(viewParentB, this.f12734c, i10);
            d(i10, null);
        }
    }

    public void dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        a(i10, i11, i12, i13, iArr, i14, iArr2);
    }
}
