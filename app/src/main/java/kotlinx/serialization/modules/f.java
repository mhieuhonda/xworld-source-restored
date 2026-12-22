package kotlinx.serialization.modules;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    public static final class a implements Function1 {
        public static final a INSTANCE = new a();

        public final void invoke(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((b) obj);
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public static final d EmptySerializersModule() {
        return i.getEmptySerializersModule();
    }

    @NotNull
    public static final d SerializersModule(@NotNull Function1<? super e, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        e eVar = new e();
        builderAction.invoke(eVar);
        return eVar.build();
    }

    public static final /* synthetic */ <T> void contextual(e eVar, yc.b serializer) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        eVar.contextual(Reflection.getOrCreateKotlinClass(Object.class), serializer);
    }

    public static final <Base> void polymorphic(@NotNull e eVar, @NotNull kotlin.reflect.d baseClass, yc.b bVar, @NotNull Function1<? super b, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        b bVar2 = new b(baseClass, bVar);
        builderAction.invoke(bVar2);
        bVar2.buildTo(eVar);
    }

    public static /* synthetic */ void polymorphic$default(e eVar, kotlin.reflect.d baseClass, yc.b bVar, Function1 builderAction, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        if ((i10 & 4) != 0) {
            builderAction = a.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        b bVar2 = new b(baseClass, bVar);
        builderAction.invoke(bVar2);
        bVar2.buildTo(eVar);
    }

    public static final /* synthetic */ <T> d serializersModuleOf(yc.b serializer) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return serializersModuleOf(Reflection.getOrCreateKotlinClass(Object.class), serializer);
    }

    @NotNull
    public static final <T> d serializersModuleOf(@NotNull kotlin.reflect.d kClass, @NotNull yc.b serializer) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        e eVar = new e();
        eVar.contextual(kClass, serializer);
        return eVar.build();
    }
}
