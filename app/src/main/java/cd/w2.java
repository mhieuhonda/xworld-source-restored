package cd;

import ad.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class w2 implements yc.b {

    @NotNull
    public static final w2 INSTANCE = new w2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.f f16698a = new n2("kotlin.String", e.i.INSTANCE);

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return f16698a;
    }

    @Override // yc.b, yc.a
    @NotNull
    public String deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.decodeString();
    }

    @Override // yc.b, yc.n
    public void serialize(@NotNull bd.g encoder, @NotNull String value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.encodeString(value);
    }
}
