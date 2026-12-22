package kotlinx.serialization.modules;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.h;
import org.jetbrains.annotations.NotNull;
import yc.n;

/* JADX INFO: loaded from: classes7.dex */
public interface h {

    public static final class a {
        public static yc.b b(yc.b bVar, List it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return bVar;
        }

        public static <T> void contextual(@NotNull h hVar, @NotNull kotlin.reflect.d kClass, @NotNull final yc.b serializer) {
            Intrinsics.checkNotNullParameter(kClass, "kClass");
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            hVar.contextual(kClass, new Function1() { // from class: kotlinx.serialization.modules.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return h.a.b(serializer, (List) obj);
                }
            });
        }

        public static <Base> void polymorphicDefault(@NotNull h hVar, @NotNull kotlin.reflect.d baseClass, @NotNull Function1<? super String, ? extends yc.a> defaultDeserializerProvider) {
            Intrinsics.checkNotNullParameter(baseClass, "baseClass");
            Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
            hVar.polymorphicDefaultDeserializer(baseClass, defaultDeserializerProvider);
        }
    }

    <T> void contextual(@NotNull kotlin.reflect.d dVar, @NotNull Function1<? super List<? extends yc.b>, ? extends yc.b> function1);

    <T> void contextual(@NotNull kotlin.reflect.d dVar, @NotNull yc.b bVar);

    <Base, Sub extends Base> void polymorphic(@NotNull kotlin.reflect.d dVar, @NotNull kotlin.reflect.d dVar2, @NotNull yc.b bVar);

    <Base> void polymorphicDefault(@NotNull kotlin.reflect.d dVar, @NotNull Function1<? super String, ? extends yc.a> function1);

    <Base> void polymorphicDefaultDeserializer(@NotNull kotlin.reflect.d dVar, @NotNull Function1<? super String, ? extends yc.a> function1);

    <Base> void polymorphicDefaultSerializer(@NotNull kotlin.reflect.d dVar, @NotNull Function1<? super Base, ? extends n> function1);
}
