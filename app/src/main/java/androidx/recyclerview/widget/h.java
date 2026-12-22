package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f14862a = new a();

    public class a implements Comparator {
        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            return dVar.f14865x - dVar2.f14865x;
        }
    }

    public static abstract class b {
        public abstract boolean areContentsTheSame(int i10, int i11);

        public abstract boolean areItemsTheSame(int i10, int i11);

        public Object getChangePayload(int i10, int i11) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f14863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14864b;

        public c(int i10) {
            int[] iArr = new int[i10];
            this.f14863a = iArr;
            this.f14864b = iArr.length / 2;
        }

        public int[] a() {
            return this.f14863a;
        }

        public int b(int i10) {
            return this.f14863a[i10 + this.f14864b];
        }

        public void c(int i10, int i11) {
            this.f14863a[i10 + this.f14864b] = i11;
        }

        public void fill(int i10) {
            Arrays.fill(this.f14863a, i10);
        }
    }

    public static class d {
        public final int size;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f14865x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f14866y;

        public d(int i10, int i11, int i12) {
            this.f14865x = i10;
            this.f14866y = i11;
            this.size = i12;
        }

        public int a() {
            return this.f14865x + this.size;
        }

        public int b() {
            return this.f14866y + this.size;
        }
    }

    public static class e {
        public static final int NO_POSITION = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f14867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f14868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f14869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f14870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f14871e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f14872f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f14873g;

        public e(b bVar, List list, int[] iArr, int[] iArr2, boolean z10) {
            this.f14867a = list;
            this.f14868b = iArr;
            this.f14869c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f14870d = bVar;
            this.f14871e = bVar.getOldListSize();
            this.f14872f = bVar.getNewListSize();
            this.f14873g = z10;
            a();
            c();
        }

        public static g e(Collection collection, int i10, boolean z10) {
            g gVar;
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    gVar = null;
                    break;
                }
                gVar = (g) it.next();
                if (gVar.f14874a == i10 && gVar.f14876c == z10) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g gVar2 = (g) it.next();
                if (z10) {
                    gVar2.f14875b--;
                } else {
                    gVar2.f14875b++;
                }
            }
            return gVar;
        }

        public final void a() {
            d dVar = this.f14867a.isEmpty() ? null : (d) this.f14867a.get(0);
            if (dVar == null || dVar.f14865x != 0 || dVar.f14866y != 0) {
                this.f14867a.add(0, new d(0, 0, 0));
            }
            this.f14867a.add(new d(this.f14871e, this.f14872f, 0));
        }

        public final void b(int i10) {
            int size = this.f14867a.size();
            int iB = 0;
            for (int i11 = 0; i11 < size; i11++) {
                d dVar = (d) this.f14867a.get(i11);
                while (iB < dVar.f14866y) {
                    if (this.f14869c[iB] == 0 && this.f14870d.areItemsTheSame(i10, iB)) {
                        int i12 = this.f14870d.areContentsTheSame(i10, iB) ? 8 : 4;
                        this.f14868b[i10] = (iB << 4) | i12;
                        this.f14869c[iB] = (i10 << 4) | i12;
                        return;
                    }
                    iB++;
                }
                iB = dVar.b();
            }
        }

        public final void c() {
            for (d dVar : this.f14867a) {
                for (int i10 = 0; i10 < dVar.size; i10++) {
                    int i11 = dVar.f14865x + i10;
                    int i12 = dVar.f14866y + i10;
                    int i13 = this.f14870d.areContentsTheSame(i11, i12) ? 1 : 2;
                    this.f14868b[i11] = (i12 << 4) | i13;
                    this.f14869c[i12] = (i11 << 4) | i13;
                }
            }
            if (this.f14873g) {
                d();
            }
        }

        public int convertNewPositionToOld(int i10) {
            if (i10 >= 0 && i10 < this.f14872f) {
                int i11 = this.f14869c[i10];
                if ((i11 & 15) == 0) {
                    return -1;
                }
                return i11 >> 4;
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i10 + ", new list size = " + this.f14872f);
        }

        public int convertOldPositionToNew(int i10) {
            if (i10 >= 0 && i10 < this.f14871e) {
                int i11 = this.f14868b[i10];
                if ((i11 & 15) == 0) {
                    return -1;
                }
                return i11 >> 4;
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i10 + ", old list size = " + this.f14871e);
        }

        public final void d() {
            int iA = 0;
            for (d dVar : this.f14867a) {
                while (iA < dVar.f14865x) {
                    if (this.f14868b[iA] == 0) {
                        b(iA);
                    }
                    iA++;
                }
                iA = dVar.a();
            }
        }

        public void dispatchUpdatesTo(@NonNull RecyclerView.Adapter adapter) {
            dispatchUpdatesTo(new androidx.recyclerview.widget.b(adapter));
        }

        public void dispatchUpdatesTo(@NonNull o oVar) {
            int i10;
            androidx.recyclerview.widget.e eVar = oVar instanceof androidx.recyclerview.widget.e ? (androidx.recyclerview.widget.e) oVar : new androidx.recyclerview.widget.e(oVar);
            int i11 = this.f14871e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = this.f14871e;
            int i13 = this.f14872f;
            for (int size = this.f14867a.size() - 1; size >= 0; size--) {
                d dVar = (d) this.f14867a.get(size);
                int iA = dVar.a();
                int iB = dVar.b();
                while (true) {
                    if (i12 <= iA) {
                        break;
                    }
                    i12--;
                    int i14 = this.f14868b[i12];
                    if ((i14 & 12) != 0) {
                        int i15 = i14 >> 4;
                        g gVarE = e(arrayDeque, i15, false);
                        if (gVarE != null) {
                            int i16 = (i11 - gVarE.f14875b) - 1;
                            eVar.onMoved(i12, i16);
                            if ((i14 & 4) != 0) {
                                eVar.onChanged(i16, 1, this.f14870d.getChangePayload(i12, i15));
                            }
                        } else {
                            arrayDeque.add(new g(i12, (i11 - i12) - 1, true));
                        }
                    } else {
                        eVar.onRemoved(i12, 1);
                        i11--;
                    }
                }
                while (i13 > iB) {
                    i13--;
                    int i17 = this.f14869c[i13];
                    if ((i17 & 12) != 0) {
                        int i18 = i17 >> 4;
                        g gVarE2 = e(arrayDeque, i18, true);
                        if (gVarE2 == null) {
                            arrayDeque.add(new g(i13, i11 - i12, false));
                        } else {
                            eVar.onMoved((i11 - gVarE2.f14875b) - 1, i12);
                            if ((i17 & 4) != 0) {
                                eVar.onChanged(i12, 1, this.f14870d.getChangePayload(i18, i13));
                            }
                        }
                    } else {
                        eVar.onInserted(i12, 1);
                        i11++;
                    }
                }
                int i19 = dVar.f14865x;
                int i20 = dVar.f14866y;
                for (i10 = 0; i10 < dVar.size; i10++) {
                    if ((this.f14868b[i19] & 15) == 2) {
                        eVar.onChanged(i19, 1, this.f14870d.getChangePayload(i19, i20));
                    }
                    i19++;
                    i20++;
                }
                i12 = dVar.f14865x;
                i13 = dVar.f14866y;
            }
            eVar.dispatchLastEvent();
        }
    }

    public static abstract class f {
        public abstract boolean areContentsTheSame(@NonNull Object obj, @NonNull Object obj2);

        public abstract boolean areItemsTheSame(@NonNull Object obj, @NonNull Object obj2);

        public Object getChangePayload(@NonNull Object obj, @NonNull Object obj2) {
            return null;
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14876c;

        public g(int i10, int i11, boolean z10) {
            this.f14874a = i10;
            this.f14875b = i11;
            this.f14876c = z10;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$h, reason: collision with other inner class name */
    public static class C0220h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14880d;

        public C0220h() {
        }

        public int a() {
            return this.f14880d - this.f14879c;
        }

        public int b() {
            return this.f14878b - this.f14877a;
        }

        public C0220h(int i10, int i11, int i12, int i13) {
            this.f14877a = i10;
            this.f14878b = i11;
            this.f14879c = i12;
            this.f14880d = i13;
        }
    }

    public static class i {
        public int endX;
        public int endY;
        public boolean reverse;
        public int startX;
        public int startY;

        public int a() {
            return Math.min(this.endX - this.startX, this.endY - this.startY);
        }

        public boolean b() {
            return this.endY - this.startY != this.endX - this.startX;
        }

        public boolean c() {
            return this.endY - this.startY > this.endX - this.startX;
        }

        public d d() {
            if (b()) {
                return this.reverse ? new d(this.startX, this.startY, a()) : c() ? new d(this.startX, this.startY + 1, a()) : new d(this.startX + 1, this.startY, a());
            }
            int i10 = this.startX;
            return new d(i10, this.startY, this.endX - i10);
        }
    }

    public static i a(C0220h c0220h, b bVar, c cVar, c cVar2, int i10) {
        int iB;
        int i11;
        int i12;
        boolean z10 = (c0220h.b() - c0220h.a()) % 2 == 0;
        int iB2 = c0220h.b() - c0220h.a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && cVar2.b(i14 + 1) < cVar2.b(i14 - 1))) {
                iB = cVar2.b(i14 + 1);
                i11 = iB;
            } else {
                iB = cVar2.b(i14 - 1);
                i11 = iB - 1;
            }
            int i15 = c0220h.f14880d - ((c0220h.f14878b - i11) - i14);
            int i16 = (i10 == 0 || i11 != iB) ? i15 : i15 + 1;
            while (i11 > c0220h.f14877a && i15 > c0220h.f14879c && bVar.areItemsTheSame(i11 - 1, i15 - 1)) {
                i11--;
                i15--;
            }
            cVar2.c(i14, i11);
            if (z10 && (i12 = iB2 - i14) >= i13 && i12 <= i10 && cVar.b(i12) >= i11) {
                i iVar = new i();
                iVar.startX = i11;
                iVar.startY = i15;
                iVar.endX = iB;
                iVar.endY = i16;
                iVar.reverse = true;
                return iVar;
            }
        }
        return null;
    }

    public static i b(C0220h c0220h, b bVar, c cVar, c cVar2, int i10) {
        int iB;
        int i11;
        int i12;
        boolean z10 = Math.abs(c0220h.b() - c0220h.a()) % 2 == 1;
        int iB2 = c0220h.b() - c0220h.a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && cVar.b(i14 + 1) > cVar.b(i14 - 1))) {
                iB = cVar.b(i14 + 1);
                i11 = iB;
            } else {
                iB = cVar.b(i14 - 1);
                i11 = iB + 1;
            }
            int i15 = (c0220h.f14879c + (i11 - c0220h.f14877a)) - i14;
            int i16 = (i10 == 0 || i11 != iB) ? i15 : i15 - 1;
            while (i11 < c0220h.f14878b && i15 < c0220h.f14880d && bVar.areItemsTheSame(i11, i15)) {
                i11++;
                i15++;
            }
            cVar.c(i14, i11);
            if (z10 && (i12 = iB2 - i14) >= i13 + 1 && i12 <= i10 - 1 && cVar2.b(i12) <= i11) {
                i iVar = new i();
                iVar.startX = iB;
                iVar.startY = i16;
                iVar.endX = i11;
                iVar.endY = i15;
                iVar.reverse = false;
                return iVar;
            }
        }
        return null;
    }

    public static i c(C0220h c0220h, b bVar, c cVar, c cVar2) {
        if (c0220h.b() >= 1 && c0220h.a() >= 1) {
            int iB = ((c0220h.b() + c0220h.a()) + 1) / 2;
            cVar.c(1, c0220h.f14877a);
            cVar2.c(1, c0220h.f14878b);
            for (int i10 = 0; i10 < iB; i10++) {
                i iVarB = b(c0220h, bVar, cVar, cVar2, i10);
                if (iVarB != null) {
                    return iVarB;
                }
                i iVarA = a(c0220h, bVar, cVar, cVar2, i10);
                if (iVarA != null) {
                    return iVarA;
                }
            }
        }
        return null;
    }

    @NonNull
    public static e calculateDiff(@NonNull b bVar) {
        return calculateDiff(bVar, true);
    }

    @NonNull
    public static e calculateDiff(@NonNull b bVar, boolean z10) {
        int oldListSize = bVar.getOldListSize();
        int newListSize = bVar.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0220h(0, oldListSize, 0, newListSize));
        int i10 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        c cVar = new c(i10);
        c cVar2 = new c(i10);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0220h c0220h = (C0220h) arrayList2.remove(arrayList2.size() - 1);
            i iVarC = c(c0220h, bVar, cVar, cVar2);
            if (iVarC != null) {
                if (iVarC.a() > 0) {
                    arrayList.add(iVarC.d());
                }
                C0220h c0220h2 = arrayList3.isEmpty() ? new C0220h() : (C0220h) arrayList3.remove(arrayList3.size() - 1);
                c0220h2.f14877a = c0220h.f14877a;
                c0220h2.f14879c = c0220h.f14879c;
                c0220h2.f14878b = iVarC.startX;
                c0220h2.f14880d = iVarC.startY;
                arrayList2.add(c0220h2);
                c0220h.f14878b = c0220h.f14878b;
                c0220h.f14880d = c0220h.f14880d;
                c0220h.f14877a = iVarC.endX;
                c0220h.f14879c = iVarC.endY;
                arrayList2.add(c0220h);
            } else {
                arrayList3.add(c0220h);
            }
        }
        Collections.sort(arrayList, f14862a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z10);
    }
}
