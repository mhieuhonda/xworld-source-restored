package sh;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f45649c;

    public c(byte[] bArr) {
        super(false, null);
        this.f45649c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getKeyData() {
        return org.bouncycastle.util.a.clone(this.f45649c);
    }

    public c(byte[] bArr, String str) {
        super(false, str);
        this.f45649c = org.bouncycastle.util.a.clone(bArr);
    }
}
