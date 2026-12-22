package bd;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface d {

    @NotNull
    public static final a Companion = a.f16175a;
    public static final int DECODE_DONE = -1;
    public static final int UNKNOWN_NAME = -3;

    public static final class a {
        public static final int DECODE_DONE = -1;
        public static final int UNKNOWN_NAME = -3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f16175a = new a();
    }

    public static final class b {
        public static int decodeCollectionSize(@NotNull d dVar, @NotNull ad.f descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return -1;
        }

        public static /* synthetic */ Object decodeNullableSerializableElement$default(d dVar, ad.f fVar, int i10, yc.a aVar, Object obj, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeNullableSerializableElement");
            }
            if ((i11 & 8) != 0) {
                obj = null;
            }
            return dVar.decodeNullableSerializableElement(fVar, i10, aVar, obj);
        }

        public static boolean decodeSequentially(@NotNull d dVar) {
            return false;
        }

        public static /* synthetic */ Object decodeSerializableElement$default(d dVar, ad.f fVar, int i10, yc.a aVar, Object obj, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
            }
            if ((i11 & 8) != 0) {
                obj = null;
            }
            return dVar.decodeSerializableElement(fVar, i10, aVar, obj);
        }
    }

    boolean decodeBooleanElement(@NotNull ad.f fVar, int i10);

    byte decodeByteElement(@NotNull ad.f fVar, int i10);

    char decodeCharElement(@NotNull ad.f fVar, int i10);

    int decodeCollectionSize(@NotNull ad.f fVar);

    double decodeDoubleElement(@NotNull ad.f fVar, int i10);

    int decodeElementIndex(@NotNull ad.f fVar);

    float decodeFloatElement(@NotNull ad.f fVar, int i10);

    @NotNull
    f decodeInlineElement(@NotNull ad.f fVar, int i10);

    int decodeIntElement(@NotNull ad.f fVar, int i10);

    long decodeLongElement(@NotNull ad.f fVar, int i10);

    <T> T decodeNullableSerializableElement(@NotNull ad.f fVar, int i10, @NotNull yc.a aVar, T t10);

    boolean decodeSequentially();

    <T> T decodeSerializableElement(@NotNull ad.f fVar, int i10, @NotNull yc.a aVar, T t10);

    short decodeShortElement(@NotNull ad.f fVar, int i10);

    @NotNull
    String decodeStringElement(@NotNull ad.f fVar, int i10);

    void endStructure(@NotNull ad.f fVar);

    @NotNull
    kotlinx.serialization.modules.d getSerializersModule();
}
