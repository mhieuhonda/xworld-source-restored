package cd;

import cd.m0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class s0 {

    public static final class a implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ yc.b f16673a;

        public a(yc.b bVar) {
            this.f16673a = bVar;
        }

        @Override // cd.m0
        public yc.b[] childSerializers() {
            return new yc.b[]{this.f16673a};
        }

        @Override // cd.m0, yc.b, yc.a
        public T deserialize(bd.f decoder) {
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // cd.m0, yc.b, yc.n, yc.a
        public ad.f getDescriptor() {
            throw new IllegalStateException("unsupported");
        }

        @Override // cd.m0, yc.b, yc.n
        public void serialize(bd.g encoder, T t10) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // cd.m0
        public yc.b[] typeParametersSerializers() {
            return m0.a.typeParametersSerializers(this);
        }
    }

    @NotNull
    public static final <T> ad.f InlinePrimitiveDescriptor(@NotNull String name, @NotNull yc.b primitiveSerializer) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        return new r0(name, new a(primitiveSerializer));
    }
}
