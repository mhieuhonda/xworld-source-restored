package cd;

import ad.e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r3 implements yc.b {

    @NotNull
    public static final r3 INSTANCE = new r3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.f f16672a = new n2("kotlin.uuid.Uuid", e.i.INSTANCE);

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return f16672a;
    }

    @Override // yc.b, yc.a
    @NotNull
    public Uuid deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Uuid.INSTANCE.parse(decoder.decodeString());
    }

    @Override // yc.b, yc.n
    public void serialize(@NotNull bd.g encoder, @NotNull Uuid value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.encodeString(value.toString());
    }
}
