package bl;

/* JADX INFO: loaded from: classes7.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f16247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public StringBuffer f16248d;

    public f0(String str) {
        this(str, kotlinx.serialization.json.internal.b.COMMA);
    }

    public boolean hasMoreTokens() {
        return this.f16246b != this.f16245a.length();
    }

    public String nextToken() {
        if (this.f16246b == this.f16245a.length()) {
            return null;
        }
        int i10 = this.f16246b + 1;
        this.f16248d.setLength(0);
        boolean z10 = false;
        boolean z11 = false;
        while (i10 != this.f16245a.length()) {
            char cCharAt = this.f16245a.charAt(i10);
            if (cCharAt == '\"') {
                if (!z10) {
                    z11 = !z11;
                }
                this.f16248d.append(cCharAt);
            } else if (z10 || z11) {
                this.f16248d.append(cCharAt);
            } else {
                if (cCharAt == '\\') {
                    this.f16248d.append(cCharAt);
                    z10 = true;
                } else {
                    if (cCharAt == this.f16247c) {
                        break;
                    }
                    this.f16248d.append(cCharAt);
                }
                i10++;
            }
            z10 = false;
            i10++;
        }
        this.f16246b = i10;
        return this.f16248d.toString();
    }

    public f0(String str, char c10) {
        this.f16248d = new StringBuffer();
        this.f16245a = str;
        this.f16246b = -1;
        this.f16247c = c10;
    }
}
