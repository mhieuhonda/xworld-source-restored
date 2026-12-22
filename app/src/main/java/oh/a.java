package oh;

/* JADX INFO: loaded from: classes7.dex */
public class a extends eg.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final short[] f34205b;

    public a(short[] sArr) {
        super(true);
        this.f34205b = org.bouncycastle.util.a.clone(sArr);
    }

    public short[] getSecData() {
        return org.bouncycastle.util.a.clone(this.f34205b);
    }
}
