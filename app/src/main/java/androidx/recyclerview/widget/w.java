package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f14949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f14950b = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14951a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14954d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14955e;

        public void a(int i10) {
            this.f14951a = i10 | this.f14951a;
        }

        public boolean b() {
            int i10 = this.f14951a;
            if ((i10 & 7) != 0 && (i10 & c(this.f14954d, this.f14952b)) == 0) {
                return false;
            }
            int i11 = this.f14951a;
            if ((i11 & 112) != 0 && (i11 & (c(this.f14954d, this.f14953c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f14951a;
            if ((i12 & 1792) != 0 && (i12 & (c(this.f14955e, this.f14952b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f14951a;
            return (i13 & 28672) == 0 || (i13 & (c(this.f14955e, this.f14953c) << 12)) != 0;
        }

        public int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        public void d() {
            this.f14951a = 0;
        }

        public void e(int i10, int i11, int i12, int i13) {
            this.f14952b = i10;
            this.f14953c = i11;
            this.f14954d = i12;
            this.f14955e = i13;
        }
    }

    public interface b {
        View getChildAt(int i10);

        int getChildEnd(View view);

        int getChildStart(View view);

        int getParentEnd();

        int getParentStart();
    }

    public w(b bVar) {
        this.f14949a = bVar;
    }

    public View a(int i10, int i11, int i12, int i13) {
        int parentStart = this.f14949a.getParentStart();
        int parentEnd = this.f14949a.getParentEnd();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View childAt = this.f14949a.getChildAt(i10);
            this.f14950b.e(parentStart, parentEnd, this.f14949a.getChildStart(childAt), this.f14949a.getChildEnd(childAt));
            if (i12 != 0) {
                this.f14950b.d();
                this.f14950b.a(i12);
                if (this.f14950b.b()) {
                    return childAt;
                }
            }
            if (i13 != 0) {
                this.f14950b.d();
                this.f14950b.a(i13);
                if (this.f14950b.b()) {
                    view = childAt;
                }
            }
            i10 += i14;
        }
        return view;
    }

    public boolean b(View view, int i10) {
        this.f14950b.e(this.f14949a.getParentStart(), this.f14949a.getParentEnd(), this.f14949a.getChildStart(view), this.f14949a.getChildEnd(view));
        if (i10 == 0) {
            return false;
        }
        this.f14950b.d();
        this.f14950b.a(i10);
        return this.f14950b.b();
    }
}
