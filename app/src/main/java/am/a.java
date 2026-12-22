package am;

/* JADX INFO: loaded from: classes7.dex */
public class a extends il.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f423b;

    public a(byte[] bArr) {
        super(true);
        this.f423b = org.spongycastle.util.a.clone(bArr);
    }

    public byte[] getKeyData() {
        return org.spongycastle.util.a.clone(this.f423b);
    }
}
