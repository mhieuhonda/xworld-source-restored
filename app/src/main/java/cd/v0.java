package cd;

import ad.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class v0 implements yc.b {

    @NotNull
    public static final v0 INSTANCE = new v0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.f f16690a = new n2("kotlin.Int", e.f.INSTANCE);

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return f16690a;
    }

    @Override // yc.b, yc.n
    public /* bridge */ /* synthetic */ void serialize(bd.g gVar, Object obj) {
        serialize(gVar, ((Number) obj).intValue());
    }

    @Override // yc.b, yc.a
    @NotNull
    public Integer deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Integer.valueOf(decoder.decodeInt());
    }

    public void serialize(@NotNull bd.g encoder, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.encodeInt(i10);
    }
}
