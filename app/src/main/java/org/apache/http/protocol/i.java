package org.apache.http.protocol;

import java.util.LinkedList;
import org.apache.http.s;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f34949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f34950b;

    public static i create() {
        return new i();
    }

    public final c a() {
        if (this.f34949a == null) {
            this.f34949a = new c();
        }
        return this.f34949a;
    }

    public i add(org.apache.http.p pVar) {
        return addLast(pVar);
    }

    public i addAll(org.apache.http.p... pVarArr) {
        return addAllLast(pVarArr);
    }

    public i addAllFirst(org.apache.http.p... pVarArr) {
        if (pVarArr == null) {
            return this;
        }
        a().addAllFirst(pVarArr);
        return this;
    }

    public i addAllLast(org.apache.http.p... pVarArr) {
        if (pVarArr == null) {
            return this;
        }
        a().addAllLast(pVarArr);
        return this;
    }

    public i addFirst(org.apache.http.p pVar) {
        if (pVar == null) {
            return this;
        }
        a().addFirst(pVar);
        return this;
    }

    public i addLast(org.apache.http.p pVar) {
        if (pVar == null) {
            return this;
        }
        a().addLast(pVar);
        return this;
    }

    public final c b() {
        if (this.f34950b == null) {
            this.f34950b = new c();
        }
        return this.f34950b;
    }

    public h build() {
        c cVar = this.f34949a;
        LinkedList<Object> linkedListBuild = cVar != null ? cVar.build() : null;
        c cVar2 = this.f34950b;
        return new m(linkedListBuild, cVar2 != null ? cVar2.build() : null);
    }

    public i add(s sVar) {
        return addLast(sVar);
    }

    public i addAll(s... sVarArr) {
        return addAllLast(sVarArr);
    }

    public i addAllFirst(s... sVarArr) {
        if (sVarArr == null) {
            return this;
        }
        b().addAllFirst(sVarArr);
        return this;
    }

    public i addAllLast(s... sVarArr) {
        if (sVarArr == null) {
            return this;
        }
        b().addAllLast(sVarArr);
        return this;
    }

    public i addFirst(s sVar) {
        if (sVar == null) {
            return this;
        }
        b().addFirst(sVar);
        return this;
    }

    public i addLast(s sVar) {
        if (sVar == null) {
            return this;
        }
        b().addLast(sVar);
        return this;
    }
}
