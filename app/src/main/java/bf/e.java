package bf;

import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f16190d;

    public e(String str, int i10, String str2, boolean z10) {
        jf.a.notBlank(str, "Host");
        jf.a.notNegative(i10, "Port");
        jf.a.notNull(str2, "Path");
        this.f16187a = str.toLowerCase(Locale.ROOT);
        this.f16188b = i10;
        if (jf.h.isBlank(str2)) {
            this.f16189c = "/";
        } else {
            this.f16189c = str2;
        }
        this.f16190d = z10;
    }

    public String getHost() {
        return this.f16187a;
    }

    public String getPath() {
        return this.f16189c;
    }

    public int getPort() {
        return this.f16188b;
    }

    public boolean isSecure() {
        return this.f16190d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        if (this.f16190d) {
            sb2.append("(secure)");
        }
        sb2.append(this.f16187a);
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        sb2.append(Integer.toString(this.f16188b));
        sb2.append(this.f16189c);
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
        return sb2.toString();
    }
}
