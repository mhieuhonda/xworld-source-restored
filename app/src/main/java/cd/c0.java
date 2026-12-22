package cd;

import ad.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 implements yc.b {

    @NotNull
    public static final c0 INSTANCE = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.f f16572a = new n2("kotlin.Double", e.d.INSTANCE);

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return f16572a;
    }

    @Override // yc.b, yc.n
    public /* bridge */ /* synthetic */ void serialize(bd.g gVar, Object obj) {
        serialize(gVar, ((Number) obj).doubleValue());
    }

    @Override // yc.b, yc.a
    @NotNull
    public Double deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Double.valueOf(decoder.decodeDouble());
    }

    public void serialize(@NotNull bd.g encoder, double d10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.encodeDouble(d10);
    }
}
