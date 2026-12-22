package org.apache.http.conn.ssl;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34505b;

    public k(String str, int i10) {
        this.f34504a = (String) jf.a.notNull(str, "Value");
        this.f34505b = jf.a.positive(i10, "Type");
    }

    public int getType() {
        return this.f34505b;
    }

    public String getValue() {
        return this.f34504a;
    }

    public String toString() {
        return this.f34504a;
    }
}
