package cd;

import ad.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g1 implements yc.b {

    @NotNull
    public static final g1 INSTANCE = new g1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.f f16603a = new n2("kotlin.Long", e.g.INSTANCE);

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return f16603a;
    }

    @Override // yc.b, yc.n
    public /* bridge */ /* synthetic */ void serialize(bd.g gVar, Object obj) {
        serialize(gVar, ((Number) obj).longValue());
    }

    @Override // yc.b, yc.a
    @NotNull
    public Long deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Long.valueOf(decoder.decodeLong());
    }

    public void serialize(@NotNull bd.g encoder, long j10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.encodeLong(j10);
    }
}
