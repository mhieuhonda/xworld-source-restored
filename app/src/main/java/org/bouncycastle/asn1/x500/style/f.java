package org.bouncycastle.asn1.x500.style;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f35112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35113c;

    public f(String str) {
        this(str, kotlinx.serialization.json.internal.b.COMMA);
    }

    public boolean hasMoreTokens() {
        return this.f35113c < this.f35111a.length();
    }

    public String nextToken() {
        if (this.f35113c >= this.f35111a.length()) {
            return null;
        }
        int i10 = this.f35113c + 1;
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            int i11 = this.f35113c + 1;
            this.f35113c = i11;
            if (i11 < this.f35111a.length()) {
                char cCharAt = this.f35111a.charAt(this.f35113c);
                if (z10) {
                    z10 = false;
                } else if (cCharAt == '\"') {
                    z11 = !z11;
                } else if (z11) {
                    continue;
                } else if (cCharAt == '\\') {
                    z10 = true;
                } else if (cCharAt == this.f35112b) {
                    break;
                }
            } else if (z10 || z11) {
                throw new IllegalArgumentException("badly formatted directory string");
            }
        }
        return this.f35111a.substring(i10, this.f35113c);
    }

    public f(String str, char c10) {
        str.getClass();
        if (c10 == '\"' || c10 == '\\') {
            throw new IllegalArgumentException("reserved separator character");
        }
        this.f35111a = str;
        this.f35112b = c10;
        this.f35113c = str.length() < 1 ? 0 : -1;
    }
}
