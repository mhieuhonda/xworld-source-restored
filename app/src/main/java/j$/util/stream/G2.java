package j$.util.stream;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class G2 extends AbstractC1301n2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparator f29264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29265c;

    public G2(InterfaceC1320r2 interfaceC1320r2, Comparator comparator) {
        super(interfaceC1320r2);
        this.f29264b = comparator;
    }

    @Override // j$.util.stream.AbstractC1301n2, j$.util.stream.InterfaceC1320r2
    public final boolean f() {
        this.f29265c = true;
        return false;
    }
}
