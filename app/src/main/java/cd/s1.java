package cd;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class s1 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yc.b f16674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ad.f f16675b;

    public s1(@NotNull yc.b serializer) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f16674a = serializer;
        this.f16675b = new q2(serializer.getDescriptor());
    }

    @Override // yc.b, yc.a
    public Object deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.decodeNotNullMark() ? decoder.decodeSerializableValue(this.f16674a) : decoder.decodeNull();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && s1.class == obj.getClass() && Intrinsics.areEqual(this.f16674a, ((s1) obj).f16674a);
    }

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return this.f16675b;
    }

    public int hashCode() {
        return this.f16674a.hashCode();
    }

    @Override // yc.b, yc.n
    public void serialize(@NotNull bd.g encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (obj == null) {
            encoder.encodeNull();
        } else {
            encoder.encodeNotNullMark();
            encoder.encodeSerializableValue(this.f16674a, obj);
        }
    }
}
