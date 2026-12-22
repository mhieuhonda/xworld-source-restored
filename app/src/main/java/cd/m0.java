package cd;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface m0 extends yc.b {

    public static final class a {
        @NotNull
        public static <T> yc.b[] typeParametersSerializers(@NotNull m0 m0Var) {
            return j2.EMPTY_SERIALIZER_ARRAY;
        }
    }

    @NotNull
    yc.b[] childSerializers();

    @Override // yc.b, yc.a
    /* synthetic */ Object deserialize(@NotNull bd.f fVar);

    @Override // yc.b, yc.n, yc.a
    @NotNull
    /* synthetic */ ad.f getDescriptor();

    @Override // yc.b, yc.n
    /* synthetic */ void serialize(@NotNull bd.g gVar, Object obj);

    @NotNull
    yc.b[] typeParametersSerializers();
}
