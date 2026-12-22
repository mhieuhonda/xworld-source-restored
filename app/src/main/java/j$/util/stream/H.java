package j$.util.stream;

import j$.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class H extends I {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D f29266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D f29267d;

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f29275a) {
            return Optional.of(this.f29276b);
        }
        return null;
    }

    static {
        EnumC1267g3 enumC1267g3 = EnumC1267g3.REFERENCE;
        f29266c = new D(true, enumC1267g3, Optional.empty(), new C1288l(22), new C1288l(23));
        f29267d = new D(false, enumC1267g3, Optional.empty(), new C1288l(22), new C1288l(23));
    }
}
