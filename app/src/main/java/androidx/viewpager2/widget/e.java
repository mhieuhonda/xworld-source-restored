package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends RecyclerView.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewPager2.i f15620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewPager2 f15621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView f15622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayoutManager f15623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f15626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15628i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15629j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f15630k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15631l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f15632m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f15634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15635c;

        public void a() {
            this.f15633a = -1;
            this.f15634b = 0.0f;
            this.f15635c = 0;
        }
    }

    public e(ViewPager2 viewPager2) {
        this.f15621b = viewPager2;
        RecyclerView recyclerView = viewPager2.f15578j;
        this.f15622c = recyclerView;
        this.f15623d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f15626g = new a();
        o();
    }

    public final void a(int i10, float f10, int i11) {
        ViewPager2.i iVar = this.f15620a;
        if (iVar != null) {
            iVar.onPageScrolled(i10, f10, i11);
        }
    }

    public final void b(int i10) {
        ViewPager2.i iVar = this.f15620a;
        if (iVar != null) {
            iVar.onPageSelected(i10);
        }
    }

    public final void c(int i10) {
        if ((this.f15624e == 3 && this.f15625f == 0) || this.f15625f == i10) {
            return;
        }
        this.f15625f = i10;
        ViewPager2.i iVar = this.f15620a;
        if (iVar != null) {
            iVar.onPageScrollStateChanged(i10);
        }
    }

    public final int d() {
        return this.f15623d.findFirstVisibleItemPosition();
    }

    public double e() {
        r();
        a aVar = this.f15626g;
        return ((double) aVar.f15633a) + ((double) aVar.f15634b);
    }

    public int f() {
        return this.f15625f;
    }

    public boolean g() {
        return this.f15625f == 1;
    }

    public boolean h() {
        return this.f15632m;
    }

    public boolean i() {
        return this.f15625f == 0;
    }

    public final boolean j() {
        int i10 = this.f15624e;
        return i10 == 1 || i10 == 4;
    }

    public void k() {
        this.f15624e = 4;
        q(true);
    }

    public void l() {
        this.f15631l = true;
    }

    public void m() {
        if (!g() || this.f15632m) {
            this.f15632m = false;
            r();
            a aVar = this.f15626g;
            if (aVar.f15635c != 0) {
                c(2);
                return;
            }
            int i10 = aVar.f15633a;
            if (i10 != this.f15627h) {
                b(i10);
            }
            c(0);
            o();
        }
    }

    public void n(int i10, boolean z10) {
        this.f15624e = z10 ? 2 : 3;
        this.f15632m = false;
        boolean z11 = this.f15628i != i10;
        this.f15628i = i10;
        c(2);
        if (z11) {
            b(i10);
        }
    }

    public final void o() {
        this.f15624e = 0;
        this.f15625f = 0;
        this.f15626g.a();
        this.f15627h = -1;
        this.f15628i = -1;
        this.f15629j = false;
        this.f15630k = false;
        this.f15632m = false;
        this.f15631l = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
        if (!(this.f15624e == 1 && this.f15625f == 1) && i10 == 1) {
            q(false);
            return;
        }
        if (j() && i10 == 2) {
            if (this.f15630k) {
                c(2);
                this.f15629j = true;
                return;
            }
            return;
        }
        if (j() && i10 == 0) {
            r();
            if (this.f15630k) {
                a aVar = this.f15626g;
                if (aVar.f15635c == 0) {
                    int i11 = this.f15627h;
                    int i12 = aVar.f15633a;
                    if (i11 != i12) {
                        b(i12);
                    }
                }
            } else {
                int i13 = this.f15626g.f15633a;
                if (i13 != -1) {
                    a(i13, 0.0f, 0);
                }
            }
            c(0);
            o();
        }
        if (this.f15624e == 2 && i10 == 0 && this.f15631l) {
            r();
            a aVar2 = this.f15626g;
            if (aVar2.f15635c == 0) {
                int i14 = this.f15628i;
                int i15 = aVar2.f15633a;
                if (i14 != i15) {
                    if (i15 == -1) {
                        i15 = 0;
                    }
                    b(i15);
                }
                c(0);
                o();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @Override // androidx.recyclerview.widget.RecyclerView.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onScrolled(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.f15630k = r4
            r3.r()
            boolean r0 = r3.f15629j
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L37
            r3.f15629j = r2
            if (r6 > 0) goto L1f
            if (r6 != 0) goto L29
            if (r5 >= 0) goto L16
            r5 = r4
            goto L17
        L16:
            r5 = r2
        L17:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.f15621b
            boolean r6 = r6.c()
            if (r5 != r6) goto L29
        L1f:
            androidx.viewpager2.widget.e$a r5 = r3.f15626g
            int r6 = r5.f15635c
            if (r6 == 0) goto L29
            int r5 = r5.f15633a
            int r5 = r5 + r4
            goto L2d
        L29:
            androidx.viewpager2.widget.e$a r5 = r3.f15626g
            int r5 = r5.f15633a
        L2d:
            r3.f15628i = r5
            int r6 = r3.f15627h
            if (r6 == r5) goto L45
            r3.b(r5)
            goto L45
        L37:
            int r5 = r3.f15624e
            if (r5 != 0) goto L45
            androidx.viewpager2.widget.e$a r5 = r3.f15626g
            int r5 = r5.f15633a
            if (r5 != r1) goto L42
            r5 = r2
        L42:
            r3.b(r5)
        L45:
            androidx.viewpager2.widget.e$a r5 = r3.f15626g
            int r6 = r5.f15633a
            if (r6 != r1) goto L4c
            r6 = r2
        L4c:
            float r0 = r5.f15634b
            int r5 = r5.f15635c
            r3.a(r6, r0, r5)
            androidx.viewpager2.widget.e$a r5 = r3.f15626g
            int r6 = r5.f15633a
            int r0 = r3.f15628i
            if (r6 == r0) goto L5d
            if (r0 != r1) goto L6b
        L5d:
            int r5 = r5.f15635c
            if (r5 != 0) goto L6b
            int r5 = r3.f15625f
            if (r5 == r4) goto L6b
            r3.c(r2)
            r3.o()
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.e.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    public void p(ViewPager2.i iVar) {
        this.f15620a = iVar;
    }

    public final void q(boolean z10) {
        this.f15632m = z10;
        this.f15624e = z10 ? 4 : 1;
        int i10 = this.f15628i;
        if (i10 != -1) {
            this.f15627h = i10;
            this.f15628i = -1;
        } else if (this.f15627h == -1) {
            this.f15627h = d();
        }
        c(1);
    }

    public final void r() {
        int top;
        a aVar = this.f15626g;
        int iFindFirstVisibleItemPosition = this.f15623d.findFirstVisibleItemPosition();
        aVar.f15633a = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            aVar.a();
            return;
        }
        View viewFindViewByPosition = this.f15623d.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            aVar.a();
            return;
        }
        int leftDecorationWidth = this.f15623d.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = this.f15623d.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = this.f15623d.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = this.f15623d.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.f15623d.getOrientation() == 0) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - this.f15622c.getPaddingLeft();
            if (this.f15621b.c()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - this.f15622c.getPaddingTop();
        }
        int i10 = -top;
        aVar.f15635c = i10;
        if (i10 >= 0) {
            aVar.f15634b = height == 0 ? 0.0f : i10 / height;
        } else {
            if (!new androidx.viewpager2.widget.a(this.f15623d).d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f15635c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }
}
