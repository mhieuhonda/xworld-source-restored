package b5;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f16096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16098f;

    public f(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<List<byte[]>> list) {
        this.f16093a = (String) androidx.core.util.i.checkNotNull(str);
        this.f16094b = (String) androidx.core.util.i.checkNotNull(str2);
        this.f16095c = (String) androidx.core.util.i.checkNotNull(str3);
        this.f16096d = (List) androidx.core.util.i.checkNotNull(list);
        this.f16097e = 0;
        this.f16098f = a(str, str2, str3);
    }

    public final String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public String b() {
        return this.f16098f;
    }

    public List<List<byte[]>> getCertificates() {
        return this.f16096d;
    }

    public int getCertificatesArrayResId() {
        return this.f16097e;
    }

    @Deprecated
    public String getIdentifier() {
        return this.f16098f;
    }

    @NonNull
    public String getProviderAuthority() {
        return this.f16093a;
    }

    @NonNull
    public String getProviderPackage() {
        return this.f16094b;
    }

    @NonNull
    public String getQuery() {
        return this.f16095c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f16093a + ", mProviderPackage: " + this.f16094b + ", mQuery: " + this.f16095c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f16096d.size(); i10++) {
            sb2.append(" [");
            List list = (List) this.f16096d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f16097e);
        return sb2.toString();
    }

    public f(@NonNull String str, @NonNull String str2, @NonNull String str3, int i10) {
        this.f16093a = (String) androidx.core.util.i.checkNotNull(str);
        this.f16094b = (String) androidx.core.util.i.checkNotNull(str2);
        this.f16095c = (String) androidx.core.util.i.checkNotNull(str3);
        this.f16096d = null;
        androidx.core.util.i.checkArgument(i10 != 0);
        this.f16097e = i10;
        this.f16098f = a(str, str2, str3);
    }
}
