package am;

/* JADX INFO: loaded from: classes7.dex */
public class b extends il.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f424b;

    public b(byte[] bArr) {
        super(false);
        this.f424b = org.spongycastle.util.a.clone(bArr);
    }

    public byte[] getKeyData() {
        return org.spongycastle.util.a.clone(this.f424b);
    }
}
