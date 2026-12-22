package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f14817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f14818b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f14819c = new ArrayList();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f14820a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f14821b;

        public void a(int i10) {
            if (i10 < 64) {
                this.f14820a &= ~(1 << i10);
                return;
            }
            a aVar = this.f14821b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        public int b(int i10) {
            a aVar = this.f14821b;
            return aVar == null ? i10 >= 64 ? Long.bitCount(this.f14820a) : Long.bitCount(this.f14820a & ((1 << i10) - 1)) : i10 < 64 ? Long.bitCount(this.f14820a & ((1 << i10) - 1)) : aVar.b(i10 - 64) + Long.bitCount(this.f14820a);
        }

        public final void c() {
            if (this.f14821b == null) {
                this.f14821b = new a();
            }
        }

        public boolean d(int i10) {
            if (i10 < 64) {
                return (this.f14820a & (1 << i10)) != 0;
            }
            c();
            return this.f14821b.d(i10 - 64);
        }

        public void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f14821b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f14820a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f14820a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f14821b != null) {
                c();
                this.f14821b.e(0, z11);
            }
        }

        public boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f14821b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f14820a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f14820a = j12;
            long j13 = j10 - 1;
            this.f14820a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f14821b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f14821b.f(0);
            }
            return z10;
        }

        public void g() {
            this.f14820a = 0L;
            a aVar = this.f14821b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public void h(int i10) {
            if (i10 < 64) {
                this.f14820a |= 1 << i10;
            } else {
                c();
                this.f14821b.h(i10 - 64);
            }
        }

        public String toString() {
            if (this.f14821b == null) {
                return Long.toBinaryString(this.f14820a);
            }
            return this.f14821b.toString() + "xx" + Long.toBinaryString(this.f14820a);
        }
    }

    public interface b {
        void addView(View view, int i10);

        void attachViewToParent(View view, int i10, ViewGroup.LayoutParams layoutParams);

        void detachViewFromParent(int i10);

        View getChildAt(int i10);

        int getChildCount();

        RecyclerView.c0 getChildViewHolder(View view);

        int indexOfChild(View view);

        void onEnteredHiddenState(View view);

        void onLeftHiddenState(View view);

        void removeAllViews();

        void removeViewAt(int i10);
    }

    public f(b bVar) {
        this.f14817a = bVar;
    }

    public void a(View view, int i10, boolean z10) {
        int childCount = i10 < 0 ? this.f14817a.getChildCount() : h(i10);
        this.f14818b.e(childCount, z10);
        if (z10) {
            l(view);
        }
        this.f14817a.addView(view, childCount);
    }

    public void b(View view, boolean z10) {
        a(view, -1, z10);
    }

    public void c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int childCount = i10 < 0 ? this.f14817a.getChildCount() : h(i10);
        this.f14818b.e(childCount, z10);
        if (z10) {
            l(view);
        }
        this.f14817a.attachViewToParent(view, childCount, layoutParams);
    }

    public void d(int i10) {
        int iH = h(i10);
        this.f14818b.f(iH);
        this.f14817a.detachViewFromParent(iH);
    }

    public View e(int i10) {
        int size = this.f14819c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) this.f14819c.get(i11);
            RecyclerView.c0 childViewHolder = this.f14817a.getChildViewHolder(view);
            if (childViewHolder.getLayoutPosition() == i10 && !childViewHolder.isInvalid() && !childViewHolder.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    public View f(int i10) {
        return this.f14817a.getChildAt(h(i10));
    }

    public int g() {
        return this.f14817a.getChildCount() - this.f14819c.size();
    }

    public final int h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int childCount = this.f14817a.getChildCount();
        int i11 = i10;
        while (i11 < childCount) {
            int iB = i10 - (i11 - this.f14818b.b(i11));
            if (iB == 0) {
                while (this.f14818b.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iB;
        }
        return -1;
    }

    public View i(int i10) {
        return this.f14817a.getChildAt(i10);
    }

    public int j() {
        return this.f14817a.getChildCount();
    }

    public void k(View view) {
        int iIndexOfChild = this.f14817a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f14818b.h(iIndexOfChild);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void l(View view) {
        this.f14819c.add(view);
        this.f14817a.onEnteredHiddenState(view);
    }

    public int m(View view) {
        int iIndexOfChild = this.f14817a.indexOfChild(view);
        if (iIndexOfChild == -1 || this.f14818b.d(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - this.f14818b.b(iIndexOfChild);
    }

    public boolean n(View view) {
        return this.f14819c.contains(view);
    }

    public void o() {
        this.f14818b.g();
        for (int size = this.f14819c.size() - 1; size >= 0; size--) {
            this.f14817a.onLeftHiddenState((View) this.f14819c.get(size));
            this.f14819c.remove(size);
        }
        this.f14817a.removeAllViews();
    }

    public void p(View view) {
        int iIndexOfChild = this.f14817a.indexOfChild(view);
        if (iIndexOfChild < 0) {
            return;
        }
        if (this.f14818b.f(iIndexOfChild)) {
            t(view);
        }
        this.f14817a.removeViewAt(iIndexOfChild);
    }

    public void q(int i10) {
        int iH = h(i10);
        View childAt = this.f14817a.getChildAt(iH);
        if (childAt == null) {
            return;
        }
        if (this.f14818b.f(iH)) {
            t(childAt);
        }
        this.f14817a.removeViewAt(iH);
    }

    public boolean r(View view) {
        int iIndexOfChild = this.f14817a.indexOfChild(view);
        if (iIndexOfChild == -1) {
            t(view);
            return true;
        }
        if (!this.f14818b.d(iIndexOfChild)) {
            return false;
        }
        this.f14818b.f(iIndexOfChild);
        t(view);
        this.f14817a.removeViewAt(iIndexOfChild);
        return true;
    }

    public void s(View view) {
        int iIndexOfChild = this.f14817a.indexOfChild(view);
        if (iIndexOfChild < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f14818b.d(iIndexOfChild)) {
            this.f14818b.a(iIndexOfChild);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public final boolean t(View view) {
        if (!this.f14819c.remove(view)) {
            return false;
        }
        this.f14817a.onLeftHiddenState(view);
        return true;
    }

    public String toString() {
        return this.f14818b.toString() + ", hidden list:" + this.f14819c.size();
    }
}
