package org.spongycastle.asn1.x500.style;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f36683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f36685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public StringBuffer f36686d;

    public e(String str) {
        this(str, kotlinx.serialization.json.internal.b.COMMA);
    }

    public boolean hasMoreTokens() {
        return this.f36684b != this.f36683a.length();
    }

    public String nextToken() {
        if (this.f36684b == this.f36683a.length()) {
            return null;
        }
        int i10 = this.f36684b + 1;
        this.f36686d.setLength(0);
        boolean z10 = false;
        boolean z11 = false;
        while (i10 != this.f36683a.length()) {
            char cCharAt = this.f36683a.charAt(i10);
            if (cCharAt == '\"') {
                if (!z10) {
                    z11 = !z11;
                }
                this.f36686d.append(cCharAt);
            } else if (z10 || z11) {
                this.f36686d.append(cCharAt);
            } else {
                if (cCharAt == '\\') {
                    this.f36686d.append(cCharAt);
                    z10 = true;
                } else {
                    if (cCharAt == this.f36685c) {
                        break;
                    }
                    this.f36686d.append(cCharAt);
                }
                i10++;
            }
            z10 = false;
            i10++;
        }
        this.f36684b = i10;
        return this.f36686d.toString();
    }

    public e(String str, char c10) {
        this.f36686d = new StringBuffer();
        this.f36683a = str;
        this.f36684b = -1;
        this.f36685c = c10;
    }
}
