package kotlinx.serialization.modules;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: kotlinx.serialization.modules.a$a, reason: collision with other inner class name */
    public static final class C0469a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final yc.b f32773a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0469a(@NotNull yc.b serializer) {
            super(null);
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            this.f32773a = serializer;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C0469a) && Intrinsics.areEqual(((C0469a) obj).f32773a, this.f32773a);
        }

        @NotNull
        public final yc.b getSerializer() {
            return this.f32773a;
        }

        public int hashCode() {
            return this.f32773a.hashCode();
        }

        @Override // kotlinx.serialization.modules.a
        @NotNull
        public yc.b invoke(@NotNull List<? extends yc.b> typeArgumentsSerializers) {
            Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
            return this.f32773a;
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Function1 f32774a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Function1<? super List<? extends yc.b>, ? extends yc.b> provider) {
            super(null);
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.f32774a = provider;
        }

        @NotNull
        public final Function1<List<? extends yc.b>, yc.b> getProvider() {
            return this.f32774a;
        }

        @Override // kotlinx.serialization.modules.a
        @NotNull
        public yc.b invoke(@NotNull List<? extends yc.b> typeArgumentsSerializers) {
            Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
            return (yc.b) this.f32774a.invoke(typeArgumentsSerializers);
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract yc.b invoke(@NotNull List<? extends yc.b> list);

    public a() {
    }
}
