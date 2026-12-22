package bd;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface f {

    public static final class a {
        public static <T> T decodeNullableSerializableValue(@NotNull f fVar, @NotNull yc.a deserializer) {
            Intrinsics.checkNotNullParameter(deserializer, "deserializer");
            return (deserializer.getDescriptor().isNullable() || fVar.decodeNotNullMark()) ? (T) fVar.decodeSerializableValue(deserializer) : (T) fVar.decodeNull();
        }

        public static <T> T decodeSerializableValue(@NotNull f fVar, @NotNull yc.a deserializer) {
            Intrinsics.checkNotNullParameter(deserializer, "deserializer");
            return (T) deserializer.deserialize(fVar);
        }
    }

    @NotNull
    d beginStructure(@NotNull ad.f fVar);

    boolean decodeBoolean();

    byte decodeByte();

    char decodeChar();

    double decodeDouble();

    int decodeEnum(@NotNull ad.f fVar);

    float decodeFloat();

    @NotNull
    f decodeInline(@NotNull ad.f fVar);

    int decodeInt();

    long decodeLong();

    boolean decodeNotNullMark();

    Void decodeNull();

    <T> T decodeNullableSerializableValue(@NotNull yc.a aVar);

    <T> T decodeSerializableValue(@NotNull yc.a aVar);

    short decodeShort();

    @NotNull
    String decodeString();

    @NotNull
    kotlinx.serialization.modules.d getSerializersModule();
}
