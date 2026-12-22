package zf;

import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.g;

/* JADX INFO: loaded from: classes7.dex */
public class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f48181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f48182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CryptoServicePurpose f48183d;

    public b(String str, int i10) {
        this(str, i10, null, CryptoServicePurpose.ANY);
    }

    @Override // org.bouncycastle.crypto.g
    public int bitsOfSecurity() {
        return this.f48181b;
    }

    @Override // org.bouncycastle.crypto.g
    public Object getParams() {
        return this.f48182c;
    }

    @Override // org.bouncycastle.crypto.g
    public CryptoServicePurpose getPurpose() {
        return this.f48183d;
    }

    @Override // org.bouncycastle.crypto.g
    public String getServiceName() {
        return this.f48180a;
    }

    public b(String str, int i10, Object obj) {
        this(str, i10, obj, CryptoServicePurpose.ANY);
    }

    public b(String str, int i10, Object obj, CryptoServicePurpose cryptoServicePurpose) {
        this.f48180a = str;
        this.f48181b = i10;
        this.f48182c = obj;
        if (obj instanceof CryptoServicePurpose) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        this.f48183d = cryptoServicePurpose;
    }
}
