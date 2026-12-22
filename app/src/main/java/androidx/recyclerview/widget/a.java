package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements p.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.core.util.f f14774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f14775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f14776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0217a f14777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f14778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f14779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f14780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14781h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC0217a {
        RecyclerView.c0 findViewHolder(int i10);

        void markViewHoldersUpdated(int i10, int i11, Object obj);

        void offsetPositionsForAdd(int i10, int i11);

        void offsetPositionsForMove(int i10, int i11);

        void offsetPositionsForRemovingInvisible(int i10, int i11);

        void offsetPositionsForRemovingLaidOutOrNewView(int i10, int i11);

        void onDispatchFirstPass(b bVar);

        void onDispatchSecondPass(b bVar);
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f14784c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14785d;

        public b(int i10, int i11, int i12, Object obj) {
            this.f14782a = i10;
            this.f14783b = i11;
            this.f14785d = i12;
            this.f14784c = obj;
        }

        public String a() {
            int i10 = this.f14782a;
            return i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f14782a;
            if (i10 != bVar.f14782a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f14785d - this.f14783b) == 1 && this.f14785d == bVar.f14783b && this.f14783b == bVar.f14785d) {
                return true;
            }
            if (this.f14785d != bVar.f14785d || this.f14783b != bVar.f14783b) {
                return false;
            }
            Object obj2 = this.f14784c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f14784c)) {
                    return false;
                }
            } else if (bVar.f14784c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f14782a * 31) + this.f14783b) * 31) + this.f14785d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f14783b + "c:" + this.f14785d + ",p:" + this.f14784c + "]";
        }
    }

    public a(InterfaceC0217a interfaceC0217a) {
        this(interfaceC0217a, false);
    }

    public final void a(b bVar) {
        s(bVar);
    }

    public int applyPendingUpdatesToPosition(int i10) {
        int size = this.f14775b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f14775b.get(i11);
            int i12 = bVar.f14782a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f14783b;
                    if (i13 <= i10) {
                        int i14 = bVar.f14785d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f14783b;
                    if (i15 == i10) {
                        i10 = bVar.f14785d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f14785d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f14783b <= i10) {
                i10 += bVar.f14785d;
            }
        }
        return i10;
    }

    public final void b(b bVar) {
        s(bVar);
    }

    public final void c(b bVar) {
        boolean z10;
        byte b10;
        int i10 = bVar.f14783b;
        int i11 = bVar.f14785d + i10;
        byte b11 = -1;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f14777d.findViewHolder(i12) != null || e(i12)) {
                if (b11 == 0) {
                    h(obtainUpdateOp(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 1;
            } else {
                if (b11 == 1) {
                    s(obtainUpdateOp(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            b11 = b10;
        }
        if (i13 != bVar.f14785d) {
            recycleUpdateOp(bVar);
            bVar = obtainUpdateOp(2, i10, i13, null);
        }
        if (b11 == 0) {
            h(bVar);
        } else {
            s(bVar);
        }
    }

    public final void d(b bVar) {
        int i10 = bVar.f14783b;
        int i11 = bVar.f14785d + i10;
        int i12 = 0;
        byte b10 = -1;
        int i13 = i10;
        while (i10 < i11) {
            if (this.f14777d.findViewHolder(i10) != null || e(i10)) {
                if (b10 == 0) {
                    h(obtainUpdateOp(4, i13, i12, bVar.f14784c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    s(obtainUpdateOp(4, i13, i12, bVar.f14784c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 0;
            }
            i12++;
            i10++;
        }
        if (i12 != bVar.f14785d) {
            Object obj = bVar.f14784c;
            recycleUpdateOp(bVar);
            bVar = obtainUpdateOp(4, i13, i12, obj);
        }
        if (b10 == 0) {
            h(bVar);
        } else {
            s(bVar);
        }
    }

    public final boolean e(int i10) {
        int size = this.f14776c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f14776c.get(i11);
            int i12 = bVar.f14782a;
            if (i12 == 8) {
                if (k(bVar.f14785d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f14783b;
                int i14 = bVar.f14785d + i13;
                while (i13 < i14) {
                    if (k(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public void f() {
        int size = this.f14776c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14777d.onDispatchSecondPass((b) this.f14776c.get(i10));
        }
        u(this.f14776c);
        this.f14781h = 0;
    }

    public void g() {
        f();
        int size = this.f14775b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f14775b.get(i10);
            int i11 = bVar.f14782a;
            if (i11 == 1) {
                this.f14777d.onDispatchSecondPass(bVar);
                this.f14777d.offsetPositionsForAdd(bVar.f14783b, bVar.f14785d);
            } else if (i11 == 2) {
                this.f14777d.onDispatchSecondPass(bVar);
                this.f14777d.offsetPositionsForRemovingInvisible(bVar.f14783b, bVar.f14785d);
            } else if (i11 == 4) {
                this.f14777d.onDispatchSecondPass(bVar);
                this.f14777d.markViewHoldersUpdated(bVar.f14783b, bVar.f14785d, bVar.f14784c);
            } else if (i11 == 8) {
                this.f14777d.onDispatchSecondPass(bVar);
                this.f14777d.offsetPositionsForMove(bVar.f14783b, bVar.f14785d);
            }
            Runnable runnable = this.f14778e;
            if (runnable != null) {
                runnable.run();
            }
        }
        u(this.f14775b);
        this.f14781h = 0;
    }

    public final void h(b bVar) {
        int i10;
        int i11 = bVar.f14782a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iW = w(bVar.f14783b, i11);
        int i12 = bVar.f14783b;
        int i13 = bVar.f14782a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f14785d; i15++) {
            int iW2 = w(bVar.f14783b + (i10 * i15), bVar.f14782a);
            int i16 = bVar.f14782a;
            if (i16 == 2 ? iW2 != iW : !(i16 == 4 && iW2 == iW + 1)) {
                b bVarObtainUpdateOp = obtainUpdateOp(i16, iW, i14, bVar.f14784c);
                i(bVarObtainUpdateOp, i12);
                recycleUpdateOp(bVarObtainUpdateOp);
                if (bVar.f14782a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iW = iW2;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f14784c;
        recycleUpdateOp(bVar);
        if (i14 > 0) {
            b bVarObtainUpdateOp2 = obtainUpdateOp(bVar.f14782a, iW, i14, obj);
            i(bVarObtainUpdateOp2, i12);
            recycleUpdateOp(bVarObtainUpdateOp2);
        }
    }

    public void i(b bVar, int i10) {
        this.f14777d.onDispatchFirstPass(bVar);
        int i11 = bVar.f14782a;
        if (i11 == 2) {
            this.f14777d.offsetPositionsForRemovingInvisible(i10, bVar.f14785d);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f14777d.markViewHoldersUpdated(i10, bVar.f14785d, bVar.f14784c);
        }
    }

    public int j(int i10) {
        return k(i10, 0);
    }

    public int k(int i10, int i11) {
        int size = this.f14776c.size();
        while (i11 < size) {
            b bVar = (b) this.f14776c.get(i11);
            int i12 = bVar.f14782a;
            if (i12 == 8) {
                int i13 = bVar.f14783b;
                if (i13 == i10) {
                    i10 = bVar.f14785d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f14785d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f14783b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f14785d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f14785d;
                }
            }
            i11++;
        }
        return i10;
    }

    public boolean l(int i10) {
        return (i10 & this.f14781h) != 0;
    }

    public boolean m() {
        return this.f14775b.size() > 0;
    }

    public boolean n() {
        return (this.f14776c.isEmpty() || this.f14775b.isEmpty()) ? false : true;
    }

    public boolean o(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.f14775b.add(obtainUpdateOp(4, i10, i11, obj));
        this.f14781h |= 4;
        return this.f14775b.size() == 1;
    }

    @Override // androidx.recyclerview.widget.p.a
    public b obtainUpdateOp(int i10, int i11, int i12, Object obj) {
        b bVar = (b) this.f14774a.acquire();
        if (bVar == null) {
            return new b(i10, i11, i12, obj);
        }
        bVar.f14782a = i10;
        bVar.f14783b = i11;
        bVar.f14785d = i12;
        bVar.f14784c = obj;
        return bVar;
    }

    public boolean p(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f14775b.add(obtainUpdateOp(1, i10, i11, null));
        this.f14781h |= 1;
        return this.f14775b.size() == 1;
    }

    public boolean q(int i10, int i11, int i12) {
        if (i10 == i11) {
            return false;
        }
        if (i12 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f14775b.add(obtainUpdateOp(8, i10, i11, null));
        this.f14781h |= 8;
        return this.f14775b.size() == 1;
    }

    public boolean r(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f14775b.add(obtainUpdateOp(2, i10, i11, null));
        this.f14781h |= 2;
        return this.f14775b.size() == 1;
    }

    @Override // androidx.recyclerview.widget.p.a
    public void recycleUpdateOp(b bVar) {
        if (this.f14779f) {
            return;
        }
        bVar.f14784c = null;
        this.f14774a.release(bVar);
    }

    public final void s(b bVar) {
        this.f14776c.add(bVar);
        int i10 = bVar.f14782a;
        if (i10 == 1) {
            this.f14777d.offsetPositionsForAdd(bVar.f14783b, bVar.f14785d);
            return;
        }
        if (i10 == 2) {
            this.f14777d.offsetPositionsForRemovingLaidOutOrNewView(bVar.f14783b, bVar.f14785d);
            return;
        }
        if (i10 == 4) {
            this.f14777d.markViewHoldersUpdated(bVar.f14783b, bVar.f14785d, bVar.f14784c);
        } else {
            if (i10 == 8) {
                this.f14777d.offsetPositionsForMove(bVar.f14783b, bVar.f14785d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    public void t() {
        this.f14780g.b(this.f14775b);
        int size = this.f14775b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f14775b.get(i10);
            int i11 = bVar.f14782a;
            if (i11 == 1) {
                a(bVar);
            } else if (i11 == 2) {
                c(bVar);
            } else if (i11 == 4) {
                d(bVar);
            } else if (i11 == 8) {
                b(bVar);
            }
            Runnable runnable = this.f14778e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f14775b.clear();
    }

    public void u(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            recycleUpdateOp((b) list.get(i10));
        }
        list.clear();
    }

    public void v() {
        u(this.f14775b);
        u(this.f14776c);
        this.f14781h = 0;
    }

    public final int w(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.f14776c.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f14776c.get(size);
            int i14 = bVar.f14782a;
            if (i14 == 8) {
                int i15 = bVar.f14783b;
                int i16 = bVar.f14785d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f14783b = i15 + 1;
                            bVar.f14785d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f14783b = i15 - 1;
                            bVar.f14785d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        bVar.f14785d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f14785d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f14783b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f14783b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = bVar.f14783b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f14785d;
                    } else if (i14 == 2) {
                        i10 += bVar.f14785d;
                    }
                } else if (i11 == 1) {
                    bVar.f14783b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f14783b = i17 - 1;
                }
            }
        }
        for (int size2 = this.f14776c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) this.f14776c.get(size2);
            if (bVar2.f14782a == 8) {
                int i18 = bVar2.f14785d;
                if (i18 == bVar2.f14783b || i18 < 0) {
                    this.f14776c.remove(size2);
                    recycleUpdateOp(bVar2);
                }
            } else if (bVar2.f14785d <= 0) {
                this.f14776c.remove(size2);
                recycleUpdateOp(bVar2);
            }
        }
        return i10;
    }

    public a(InterfaceC0217a interfaceC0217a, boolean z10) {
        this.f14774a = new androidx.core.util.g(30);
        this.f14775b = new ArrayList();
        this.f14776c = new ArrayList();
        this.f14781h = 0;
        this.f14777d = interfaceC0217a;
        this.f14779f = z10;
        this.f14780g = new p(this);
    }
}
