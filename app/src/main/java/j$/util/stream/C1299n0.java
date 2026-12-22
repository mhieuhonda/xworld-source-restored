package j$.util.stream;

import java.util.function.Predicate;

/* JADX INFO: renamed from: j$.util.stream.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1299n0 extends AbstractC1318r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EnumC1323s0 f29540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Predicate f29541d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1299n0(EnumC1323s0 enumC1323s0, Predicate predicate) {
        super(enumC1323s0);
        this.f29540c = enumC1323s0;
        this.f29541d = predicate;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.f29577a) {
            return;
        }
        boolean zTest = this.f29541d.test(obj);
        EnumC1323s0 enumC1323s0 = this.f29540c;
        if (zTest == enumC1323s0.f29584a) {
            this.f29577a = true;
            this.f29578b = enumC1323s0.f29585b;
        }
    }
}
