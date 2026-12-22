package il;

/* JADX INFO: loaded from: classes7.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f25766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25767c;

    public l(byte[] bArr, int i10) {
        this(bArr, i10, -1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (lVar.f25767c != this.f25767c) {
            return false;
        }
        return org.spongycastle.util.a.areEqual(this.f25766b, lVar.f25766b);
    }

    public int getCounter() {
        return this.f25767c;
    }

    public byte[] getSeed() {
        return this.f25766b;
    }

    public int getUsageIndex() {
        return this.f25765a;
    }

    public int hashCode() {
        return this.f25767c ^ org.spongycastle.util.a.hashCode(this.f25766b);
    }

    public l(byte[] bArr, int i10, int i11) {
        this.f25766b = bArr;
        this.f25767c = i10;
        this.f25765a = i11;
    }
}
