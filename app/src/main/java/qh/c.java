package qh;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f43534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f43535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f43536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f43537f;

    public c(b bVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(true, bVar);
        this.f43534c = org.bouncycastle.util.a.clone(bArr);
        this.f43535d = org.bouncycastle.util.a.clone(bArr2);
        this.f43536e = org.bouncycastle.util.a.clone(bArr3);
        this.f43537f = org.bouncycastle.util.a.clone(bArr4);
    }

    public byte[] getEnca() {
        return org.bouncycastle.util.a.clone(this.f43534c);
    }

    public byte[] getEncoded() {
        byte[] bArr = new byte[getParameters().getPrivateKeyBytes()];
        byte[] bArr2 = this.f43534c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArr3 = this.f43535d;
        System.arraycopy(bArr3, 0, bArr, this.f43534c.length, bArr3.length);
        byte[] bArr4 = this.f43536e;
        System.arraycopy(bArr4, 0, bArr, this.f43534c.length + this.f43535d.length, bArr4.length);
        byte[] bArr5 = this.f43537f;
        System.arraycopy(bArr5, 0, bArr, this.f43534c.length + this.f43535d.length + this.f43536e.length, bArr5.length);
        return bArr;
    }

    public byte[] getHash() {
        return org.bouncycastle.util.a.clone(this.f43537f);
    }

    public byte[] getPk() {
        return org.bouncycastle.util.a.clone(this.f43535d);
    }

    public byte[] getRho() {
        return org.bouncycastle.util.a.clone(this.f43536e);
    }
}
