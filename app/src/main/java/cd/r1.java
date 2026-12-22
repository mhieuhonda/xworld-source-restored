package cd;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r1 implements yc.b {

    @NotNull
    public static final r1 INSTANCE = new r1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.f f16671a = q1.INSTANCE;

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return f16671a;
    }

    @Override // yc.b, yc.a
    @NotNull
    public Void deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        throw new SerializationException("'kotlin.Nothing' does not have instances");
    }

    @Override // yc.b, yc.n
    public void serialize(@NotNull bd.g encoder, @NotNull Void value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        throw new SerializationException("'kotlin.Nothing' cannot be serialized");
    }
}
