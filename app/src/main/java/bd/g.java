package bd;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yc.n;

/* JADX INFO: loaded from: classes6.dex */
public interface g {
    @NotNull
    e beginCollection(@NotNull ad.f fVar, int i10);

    @NotNull
    e beginStructure(@NotNull ad.f fVar);

    void encodeBoolean(boolean z10);

    void encodeByte(byte b10);

    void encodeChar(char c10);

    void encodeDouble(double d10);

    void encodeEnum(@NotNull ad.f fVar, int i10);

    void encodeFloat(float f10);

    @NotNull
    g encodeInline(@NotNull ad.f fVar);

    void encodeInt(int i10);

    void encodeLong(long j10);

    void encodeNotNullMark();

    void encodeNull();

    <T> void encodeNullableSerializableValue(@NotNull n nVar, T t10);

    <T> void encodeSerializableValue(@NotNull n nVar, T t10);

    void encodeShort(short s10);

    void encodeString(@NotNull String str);

    @NotNull
    kotlinx.serialization.modules.d getSerializersModule();

    public static final class a {
        @NotNull
        public static e beginCollection(@NotNull g gVar, @NotNull ad.f descriptor, int i10) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return gVar.beginStructure(descriptor);
        }

        public static <T> void encodeNullableSerializableValue(@NotNull g gVar, @NotNull n serializer, T t10) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            if (serializer.getDescriptor().isNullable()) {
                gVar.encodeSerializableValue(serializer, t10);
            } else if (t10 == null) {
                gVar.encodeNull();
            } else {
                gVar.encodeNotNullMark();
                gVar.encodeSerializableValue(serializer, t10);
            }
        }

        public static <T> void encodeSerializableValue(@NotNull g gVar, @NotNull n serializer, T t10) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            serializer.serialize(gVar, t10);
        }

        public static void encodeNotNullMark(@NotNull g gVar) {
        }
    }
}
