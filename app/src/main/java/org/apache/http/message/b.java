package org.apache.http.message;

import org.apache.http.t;

/* JADX INFO: loaded from: classes7.dex */
public class b implements org.apache.http.e, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t[] f34920c;

    public b(String str, String str2, t[] tVarArr) {
        this.f34918a = (String) jf.a.notNull(str, "Name");
        this.f34919b = str2;
        if (tVarArr != null) {
            this.f34920c = tVarArr;
        } else {
            this.f34920c = new t[0];
        }
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof org.apache.http.e) {
            b bVar = (b) obj;
            if (this.f34918a.equals(bVar.f34918a) && jf.f.equals(this.f34919b, bVar.f34919b) && jf.f.equals((Object[]) this.f34920c, (Object[]) bVar.f34920c)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.http.e
    public String getName() {
        return this.f34918a;
    }

    @Override // org.apache.http.e
    public t getParameter(int i10) {
        return this.f34920c[i10];
    }

    @Override // org.apache.http.e
    public t getParameterByName(String str) {
        jf.a.notNull(str, "Name");
        for (t tVar : this.f34920c) {
            if (tVar.getName().equalsIgnoreCase(str)) {
                return tVar;
            }
        }
        return null;
    }

    @Override // org.apache.http.e
    public int getParameterCount() {
        return this.f34920c.length;
    }

    @Override // org.apache.http.e
    public t[] getParameters() {
        return (t[]) this.f34920c.clone();
    }

    @Override // org.apache.http.e
    public String getValue() {
        return this.f34919b;
    }

    public int hashCode() {
        int iHashCode = jf.f.hashCode(jf.f.hashCode(17, this.f34918a), this.f34919b);
        for (t tVar : this.f34920c) {
            iHashCode = jf.f.hashCode(iHashCode, tVar);
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f34918a);
        if (this.f34919b != null) {
            sb2.append("=");
            sb2.append(this.f34919b);
        }
        for (t tVar : this.f34920c) {
            sb2.append("; ");
            sb2.append(tVar);
        }
        return sb2.toString();
    }

    public b(String str, String str2) {
        this(str, str2, null);
    }
}
