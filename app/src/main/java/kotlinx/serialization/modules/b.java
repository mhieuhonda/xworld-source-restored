package kotlinx.serialization.modules;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.d f32775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yc.b f32776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f32777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function1 f32778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f32779e;

    public b(@NotNull kotlin.reflect.d baseClass, yc.b bVar) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        this.f32775a = baseClass;
        this.f32776b = bVar;
        this.f32777c = new ArrayList();
    }

    public final void buildTo(@NotNull e builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        yc.b bVar = this.f32776b;
        if (bVar != null) {
            kotlin.reflect.d dVar = this.f32775a;
            e.registerPolymorphicSerializer$default(builder, dVar, dVar, bVar, false, 8, null);
        }
        for (Pair pair : this.f32777c) {
            kotlin.reflect.d dVar2 = (kotlin.reflect.d) pair.component1();
            yc.b bVar2 = (yc.b) pair.component2();
            kotlin.reflect.d dVar3 = this.f32775a;
            Intrinsics.checkNotNull(dVar2, "null cannot be cast to non-null type kotlin.reflect.KClass<Base of kotlinx.serialization.modules.PolymorphicModuleBuilder>");
            Intrinsics.checkNotNull(bVar2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            e.registerPolymorphicSerializer$default(builder, dVar3, dVar2, bVar2, false, 8, null);
        }
        Function1 function1 = this.f32778d;
        if (function1 != null) {
            builder.registerDefaultPolymorphicSerializer(this.f32775a, function1, false);
        }
        Function1<? super String, ? extends yc.a> function12 = this.f32779e;
        if (function12 != null) {
            builder.registerDefaultPolymorphicDeserializer(this.f32775a, function12, false);
        }
    }

    /* JADX INFO: renamed from: default, reason: not valid java name */
    public final void m5280default(@NotNull Function1<? super String, ? extends yc.a> defaultSerializerProvider) {
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
        defaultDeserializer(defaultSerializerProvider);
    }

    public final void defaultDeserializer(@NotNull Function1<? super String, ? extends yc.a> defaultDeserializerProvider) {
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
        if (this.f32779e == null) {
            this.f32779e = defaultDeserializerProvider;
            return;
        }
        throw new IllegalArgumentException(("Default deserializer provider is already registered for class " + this.f32775a + ": " + this.f32779e).toString());
    }

    public final <T> void subclass(@NotNull kotlin.reflect.d subclass, @NotNull yc.b serializer) {
        Intrinsics.checkNotNullParameter(subclass, "subclass");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f32777c.add(m.to(subclass, serializer));
    }

    public /* synthetic */ b(kotlin.reflect.d dVar, yc.b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, (i10 & 2) != 0 ? null : bVar);
    }
}
