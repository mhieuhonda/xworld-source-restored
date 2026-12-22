package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface n extends kotlin.reflect.jvm.internal.impl.serialization.deserialization.p {

    public static abstract class a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.n$a$a, reason: collision with other inner class name */
        public static final class C0446a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p f31454a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final byte[] f31455b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0446a(@NotNull p kotlinJvmBinaryClass, byte[] bArr) {
                super(null);
                Intrinsics.checkNotNullParameter(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                this.f31454a = kotlinJvmBinaryClass;
                this.f31455b = bArr;
            }

            @NotNull
            public final p getKotlinJvmBinaryClass() {
                return this.f31454a;
            }

            public /* synthetic */ C0446a(p pVar, byte[] bArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(pVar, (i10 & 2) != 0 ? null : bArr);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p toKotlinJvmBinaryClass() {
            C0446a c0446a = this instanceof C0446a ? (C0446a) this : null;
            if (c0446a != null) {
                return c0446a.getKotlinJvmBinaryClass();
            }
            return null;
        }

        public a() {
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.p
    /* synthetic */ InputStream findBuiltInsData(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    a findKotlinClassOrContent(@NotNull hc.g gVar, @NotNull mc.e eVar);

    a findKotlinClassOrContent(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull mc.e eVar);
}
