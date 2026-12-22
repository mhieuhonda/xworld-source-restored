package kotlinx.serialization.modules;

import cd.a2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.e1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.a;
import kotlinx.serialization.modules.h;
import org.jetbrains.annotations.NotNull;
import yc.n;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f32785a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f32786b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f32787c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f32788d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f32789e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32790f;

    public static /* synthetic */ void registerPolymorphicSerializer$default(e eVar, kotlin.reflect.d dVar, kotlin.reflect.d dVar2, yc.b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        eVar.registerPolymorphicSerializer(dVar, dVar2, bVar, z10);
    }

    public static /* synthetic */ void registerSerializer$default(e eVar, kotlin.reflect.d dVar, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        eVar.registerSerializer(dVar, aVar, z10);
    }

    @NotNull
    public final d build() {
        return new c(this.f32785a, this.f32786b, this.f32787c, this.f32788d, this.f32789e, this.f32790f);
    }

    @Override // kotlinx.serialization.modules.h
    public <T> void contextual(@NotNull kotlin.reflect.d kClass, @NotNull yc.b serializer) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        registerSerializer$default(this, kClass, new a.C0469a(serializer), false, 4, null);
    }

    public final void include(@NotNull d module) {
        Intrinsics.checkNotNullParameter(module, "module");
        module.dumpTo(this);
    }

    @Override // kotlinx.serialization.modules.h
    public <Base, Sub extends Base> void polymorphic(@NotNull kotlin.reflect.d baseClass, @NotNull kotlin.reflect.d actualClass, @NotNull yc.b actualSerializer) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(actualClass, "actualClass");
        Intrinsics.checkNotNullParameter(actualSerializer, "actualSerializer");
        registerPolymorphicSerializer$default(this, baseClass, actualClass, actualSerializer, false, 8, null);
    }

    @Override // kotlinx.serialization.modules.h
    public <Base> void polymorphicDefault(@NotNull kotlin.reflect.d dVar, @NotNull Function1<? super String, ? extends yc.a> function1) {
        h.a.polymorphicDefault(this, dVar, function1);
    }

    @Override // kotlinx.serialization.modules.h
    public <Base> void polymorphicDefaultDeserializer(@NotNull kotlin.reflect.d baseClass, @NotNull Function1<? super String, ? extends yc.a> defaultDeserializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
        registerDefaultPolymorphicDeserializer(baseClass, defaultDeserializerProvider, false);
    }

    @Override // kotlinx.serialization.modules.h
    public <Base> void polymorphicDefaultSerializer(@NotNull kotlin.reflect.d baseClass, @NotNull Function1<? super Base, ? extends n> defaultSerializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
        registerDefaultPolymorphicSerializer(baseClass, defaultSerializerProvider, false);
    }

    public final <Base> void registerDefaultPolymorphicDeserializer(@NotNull kotlin.reflect.d baseClass, @NotNull Function1<? super String, ? extends yc.a> defaultDeserializerProvider, boolean z10) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
        Function1 function1 = (Function1) this.f32789e.get(baseClass);
        if (function1 == null || Intrinsics.areEqual(function1, defaultDeserializerProvider) || z10) {
            this.f32789e.put(baseClass, defaultDeserializerProvider);
            return;
        }
        throw new IllegalArgumentException("Default deserializers provider for " + baseClass + " is already registered: " + function1);
    }

    public final <Base> void registerDefaultPolymorphicSerializer(@NotNull kotlin.reflect.d baseClass, @NotNull Function1<? super Base, ? extends n> defaultSerializerProvider, boolean z10) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
        Function1 function1 = (Function1) this.f32787c.get(baseClass);
        if (function1 == null || Intrinsics.areEqual(function1, defaultSerializerProvider) || z10) {
            this.f32787c.put(baseClass, defaultSerializerProvider);
            return;
        }
        throw new IllegalArgumentException("Default serializers provider for " + baseClass + " is already registered: " + function1);
    }

    public final <Base, Sub extends Base> void registerPolymorphicSerializer(@NotNull kotlin.reflect.d baseClass, @NotNull kotlin.reflect.d concreteClass, @NotNull yc.b concreteSerializer, boolean z10) {
        Object next;
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(concreteClass, "concreteClass");
        Intrinsics.checkNotNullParameter(concreteSerializer, "concreteSerializer");
        String serialName = concreteSerializer.getDescriptor().getSerialName();
        Map map = this.f32786b;
        Object map2 = map.get(baseClass);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(baseClass, map2);
        }
        Map map3 = (Map) map2;
        yc.b bVar = (yc.b) map3.get(concreteClass);
        Map map4 = this.f32788d;
        Object map5 = map4.get(baseClass);
        if (map5 == null) {
            map5 = new HashMap();
            map4.put(baseClass, map5);
        }
        Map map6 = (Map) map5;
        if (z10) {
            if (bVar != null) {
                map6.remove(bVar.getDescriptor().getSerialName());
            }
            map3.put(concreteClass, concreteSerializer);
            map6.put(serialName, concreteSerializer);
            return;
        }
        if (bVar != null) {
            if (!Intrinsics.areEqual(bVar, concreteSerializer)) {
                throw new SerializerAlreadyRegisteredException(baseClass, concreteClass);
            }
        }
        yc.b bVar2 = (yc.b) map6.get(serialName);
        if (bVar2 == null) {
            map3.put(concreteClass, concreteSerializer);
            map6.put(serialName, concreteSerializer);
            return;
        }
        Object obj = this.f32786b.get(baseClass);
        Intrinsics.checkNotNull(obj);
        Iterator it = e1.asSequence((Map) obj).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Map.Entry) next).getValue() == bVar2) {
                    break;
                }
            }
        }
        throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + baseClass + "' have the same serial name '" + serialName + "': '" + concreteClass + "' and '" + ((Map.Entry) next) + '\'');
    }

    public final <T> void registerSerializer(@NotNull kotlin.reflect.d forClass, @NotNull a provider, boolean z10) {
        a aVar;
        Intrinsics.checkNotNullParameter(forClass, "forClass");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (z10 || (aVar = (a) this.f32785a.get(forClass)) == null || Intrinsics.areEqual(aVar, provider)) {
            this.f32785a.put(forClass, provider);
            if (a2.isInterface(forClass)) {
                this.f32790f = true;
                return;
            }
            return;
        }
        throw new SerializerAlreadyRegisteredException("Contextual serializer or serializer provider for " + forClass + " already registered in this module");
    }

    @Override // kotlinx.serialization.modules.h
    public <T> void contextual(@NotNull kotlin.reflect.d kClass, @NotNull Function1<? super List<? extends yc.b>, ? extends yc.b> provider) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(provider, "provider");
        registerSerializer$default(this, kClass, new a.b(provider), false, 4, null);
    }
}
