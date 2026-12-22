package org.spongycastle.asn1;

/* JADX INFO: loaded from: classes7.dex */
public class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f36752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36753b = 0;

    public z1(String str) {
        this.f36752a = str;
    }

    public boolean hasMoreTokens() {
        return this.f36753b != -1;
    }

    public String nextToken() {
        int i10 = this.f36753b;
        if (i10 == -1) {
            return null;
        }
        int iIndexOf = this.f36752a.indexOf(46, i10);
        if (iIndexOf == -1) {
            String strSubstring = this.f36752a.substring(this.f36753b);
            this.f36753b = -1;
            return strSubstring;
        }
        String strSubstring2 = this.f36752a.substring(this.f36753b, iIndexOf);
        this.f36753b = iIndexOf + 1;
        return strSubstring2;
    }
}
