package j$.util.stream;

/* JADX INFO: renamed from: j$.util.stream.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1276i2 extends AbstractC1281j2 {
    @Override // j$.util.stream.AbstractC1231a
    public final boolean F0() {
        return false;
    }

    @Override // j$.util.stream.BaseStream
    public final BaseStream unordered() {
        return !EnumC1262f3.ORDERED.j(this.f29413m) ? this : new C1246c2(this, EnumC1262f3.f29480r);
    }
}
