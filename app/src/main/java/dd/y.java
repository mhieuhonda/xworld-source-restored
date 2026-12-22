package dd;

import ad.n;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.JsonDecodingException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class y implements yc.b {

    @NotNull
    public static final y INSTANCE = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.f f24164a = ad.m.buildSerialDescriptor$default("kotlinx.serialization.json.JsonNull", n.b.INSTANCE, new ad.f[0], null, 8, null);

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return f24164a;
    }

    @Override // yc.b, yc.a
    @NotNull
    public x deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        r.b(decoder);
        if (decoder.decodeNotNullMark()) {
            throw new JsonDecodingException("Expected 'null' literal");
        }
        decoder.decodeNull();
        return x.INSTANCE;
    }

    @Override // yc.b, yc.n
    public void serialize(@NotNull bd.g encoder, @NotNull x value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        r.c(encoder);
        encoder.encodeNull();
    }
}
