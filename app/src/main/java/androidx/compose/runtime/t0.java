package androidx.compose.runtime;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f8328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8330f;

    public t0(int i10, String str, int i11) {
        this.f8325a = i10;
        this.f8326b = str;
        this.f8327c = i11;
    }

    public final void a(Object obj) {
        ArrayList arrayList = this.f8328d;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        this.f8328d = arrayList;
        arrayList.add(obj);
    }

    public final void addGroupAfter(@NotNull z2 z2Var, int i10, int i11) {
        c cVarTryAnchor$runtime_release;
        ArrayList arrayList = this.f8328d;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f8328d = arrayList;
        }
        int i12 = 0;
        if (i10 >= 0 && (cVarTryAnchor$runtime_release = z2Var.tryAnchor$runtime_release(i10)) != null) {
            int size = arrayList.size();
            while (true) {
                if (i12 >= size) {
                    i12 = -1;
                    break;
                }
                Object obj = arrayList.get(i12);
                if (Intrinsics.areEqual(obj, cVarTryAnchor$runtime_release) || ((obj instanceof t0) && ((t0) obj).b(cVarTryAnchor$runtime_release))) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        arrayList.add(i12, z2Var.anchor(i11));
    }

    public final boolean b(c cVar) {
        ArrayList arrayList = this.f8328d;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = arrayList.get(i10);
                if (Intrinsics.areEqual(obj, cVar)) {
                    return true;
                }
                if ((obj instanceof t0) && ((t0) obj).b(cVar)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final t0 c() {
        Object obj;
        t0 t0VarC;
        ArrayList arrayList = this.f8328d;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                obj = arrayList.get(size);
                if ((obj instanceof t0) && !((t0) obj).f8329e) {
                    break;
                }
            }
            obj = null;
        } else {
            obj = null;
        }
        t0 t0Var = obj instanceof t0 ? (t0) obj : null;
        return (t0Var == null || (t0VarC = t0Var.c()) == null) ? this : t0VarC;
    }

    public final void close(int i10) {
        this.f8329e = true;
        this.f8330f = i10;
    }

    public final void endGrouplessCall(int i10) {
        c().close(i10);
    }

    public final boolean getClosed() {
        return this.f8329e;
    }

    public final int getDataEndOffset() {
        return this.f8330f;
    }

    public final int getDataStartOffset() {
        return this.f8327c;
    }

    public final ArrayList<Object> getGroups() {
        return this.f8328d;
    }

    public final int getKey() {
        return this.f8325a;
    }

    public final String getSourceInformation() {
        return this.f8326b;
    }

    public final boolean removeAnchor(@NotNull c cVar) {
        ArrayList arrayList = this.f8328d;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof c) {
                    if (Intrinsics.areEqual(obj, cVar)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof t0) && !((t0) obj).removeAnchor(cVar)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.f8328d = null;
                return false;
            }
        }
        return true;
    }

    public final void reportGroup(@NotNull z2 z2Var, int i10) {
        c().a(z2Var.anchor(i10));
    }

    public final void setClosed(boolean z10) {
        this.f8329e = z10;
    }

    public final void setDataEndOffset(int i10) {
        this.f8330f = i10;
    }

    public final void setGroups(ArrayList<Object> arrayList) {
        this.f8328d = arrayList;
    }

    public final void setSourceInformation(String str) {
        this.f8326b = str;
    }

    public final void startGrouplessCall(int i10, @NotNull String str, int i11) {
        c().a(new t0(i10, str, i11));
    }

    public final void reportGroup(@NotNull w2 w2Var, int i10) {
        c().a(w2Var.anchor(i10));
    }
}
