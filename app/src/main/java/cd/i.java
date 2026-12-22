package cd;

import ad.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements yc.b {

    @NotNull
    public static final i INSTANCE = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.f f16624a = new n2("kotlin.Boolean", e.a.INSTANCE);

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return f16624a;
    }

    @Override // yc.b, yc.n
    public /* bridge */ /* synthetic */ void serialize(bd.g gVar, Object obj) {
        serialize(gVar, ((Boolean) obj).booleanValue());
    }

    @Override // yc.b, yc.a
    @NotNull
    public Boolean deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Boolean.valueOf(decoder.decodeBoolean());
    }

    public void serialize(@NotNull bd.g encoder, boolean z10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.encodeBoolean(z10);
    }
}
