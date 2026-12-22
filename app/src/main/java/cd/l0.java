package cd;

import ad.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l0 implements yc.b {

    @NotNull
    public static final l0 INSTANCE = new l0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.f f16645a = new n2("kotlin.Float", e.C0004e.INSTANCE);

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return f16645a;
    }

    @Override // yc.b, yc.n
    public /* bridge */ /* synthetic */ void serialize(bd.g gVar, Object obj) {
        serialize(gVar, ((Number) obj).floatValue());
    }

    @Override // yc.b, yc.a
    @NotNull
    public Float deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Float.valueOf(decoder.decodeFloat());
    }

    public void serialize(@NotNull bd.g encoder, float f10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.encodeFloat(f10);
    }
}
