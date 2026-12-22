package bd;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yc.n;

/* JADX INFO: loaded from: classes6.dex */
public interface e {

    public static final class a {
        public static boolean shouldEncodeElementDefault(@NotNull e eVar, @NotNull ad.f descriptor, int i10) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return true;
        }
    }

    void encodeBooleanElement(@NotNull ad.f fVar, int i10, boolean z10);

    void encodeByteElement(@NotNull ad.f fVar, int i10, byte b10);

    void encodeCharElement(@NotNull ad.f fVar, int i10, char c10);

    void encodeDoubleElement(@NotNull ad.f fVar, int i10, double d10);

    void encodeFloatElement(@NotNull ad.f fVar, int i10, float f10);

    @NotNull
    g encodeInlineElement(@NotNull ad.f fVar, int i10);

    void encodeIntElement(@NotNull ad.f fVar, int i10, int i11);

    void encodeLongElement(@NotNull ad.f fVar, int i10, long j10);

    <T> void encodeNullableSerializableElement(@NotNull ad.f fVar, int i10, @NotNull n nVar, T t10);

    <T> void encodeSerializableElement(@NotNull ad.f fVar, int i10, @NotNull n nVar, T t10);

    void encodeShortElement(@NotNull ad.f fVar, int i10, short s10);

    void encodeStringElement(@NotNull ad.f fVar, int i10, @NotNull String str);

    void endStructure(@NotNull ad.f fVar);

    @NotNull
    kotlinx.serialization.modules.d getSerializersModule();

    boolean shouldEncodeElementDefault(@NotNull ad.f fVar, int i10);
}
