package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes7.dex */
public class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f35098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35099b = 0;

    public x2(String str) {
        this.f35098a = str;
    }

    public boolean hasMoreTokens() {
        return this.f35099b != -1;
    }

    public String nextToken() {
        int i10 = this.f35099b;
        if (i10 == -1) {
            return null;
        }
        int iIndexOf = this.f35098a.indexOf(46, i10);
        if (iIndexOf == -1) {
            String strSubstring = this.f35098a.substring(this.f35099b);
            this.f35099b = -1;
            return strSubstring;
        }
        String strSubstring2 = this.f35098a.substring(this.f35099b, iIndexOf);
        this.f35099b = iIndexOf + 1;
        return strSubstring2;
    }
}
