package xl;

/* JADX INFO: loaded from: classes7.dex */
public class b extends il.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f47774b;

    public b(byte[] bArr) {
        super(false);
        this.f47774b = org.spongycastle.util.a.clone(bArr);
    }

    public byte[] getPubData() {
        return org.spongycastle.util.a.clone(this.f47774b);
    }
}
