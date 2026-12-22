package cd;

import ad.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r implements yc.b {

    @NotNull
    public static final r INSTANCE = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.f f16669a = new n2("kotlin.Char", e.c.INSTANCE);

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return f16669a;
    }

    @Override // yc.b, yc.n
    public /* bridge */ /* synthetic */ void serialize(bd.g gVar, Object obj) {
        serialize(gVar, ((Character) obj).charValue());
    }

    @Override // yc.b, yc.a
    @NotNull
    public Character deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Character.valueOf(decoder.decodeChar());
    }

    public void serialize(@NotNull bd.g encoder, char c10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.encodeChar(c10);
    }
}
