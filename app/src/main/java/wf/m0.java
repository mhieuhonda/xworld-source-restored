package wf;

/* JADX INFO: loaded from: classes7.dex */
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f47474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f47476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public StringBuffer f47477d;

    public m0(String str) {
        this(str, kotlinx.serialization.json.internal.b.COMMA);
    }

    public boolean hasMoreTokens() {
        return this.f47475b != this.f47474a.length();
    }

    public String nextToken() {
        if (this.f47475b == this.f47474a.length()) {
            return null;
        }
        int i10 = this.f47475b + 1;
        this.f47477d.setLength(0);
        boolean z10 = false;
        boolean z11 = false;
        while (i10 != this.f47474a.length()) {
            char cCharAt = this.f47474a.charAt(i10);
            if (cCharAt != '\"') {
                if (!z10 && !z11) {
                    if (cCharAt == '\\') {
                        this.f47477d.append(cCharAt);
                        z10 = true;
                    } else {
                        if (cCharAt == this.f47476c) {
                            break;
                        }
                        this.f47477d.append(cCharAt);
                    }
                }
                i10++;
            } else if (!z10) {
                z11 = !z11;
            }
            this.f47477d.append(cCharAt);
            z10 = false;
            i10++;
        }
        this.f47475b = i10;
        return this.f47477d.toString();
    }

    public m0(String str, char c10) {
        this.f47477d = new StringBuffer();
        this.f47474a = str;
        this.f47475b = -1;
        this.f47476c = c10;
    }
}
