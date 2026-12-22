package kotlinx.serialization.modules;

import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yc.n;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ yc.b getContextual$default(d dVar, kotlin.reflect.d dVar2, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i10 & 2) != 0) {
            list = f0.emptyList();
        }
        return dVar.getContextual(dVar2, list);
    }

    public static /* synthetic */ void getHasInterfaceContextualSerializers$kotlinx_serialization_core$annotations() {
    }

    public abstract void dumpTo(@NotNull h hVar);

    public final /* synthetic */ yc.b getContextual(kotlin.reflect.d kclass) {
        Intrinsics.checkNotNullParameter(kclass, "kclass");
        return getContextual(kclass, f0.emptyList());
    }

    public abstract <T> yc.b getContextual(@NotNull kotlin.reflect.d dVar, @NotNull List<? extends yc.b> list);

    public abstract boolean getHasInterfaceContextualSerializers$kotlinx_serialization_core();

    public abstract <T> yc.a getPolymorphic(@NotNull kotlin.reflect.d dVar, String str);

    public abstract <T> n getPolymorphic(@NotNull kotlin.reflect.d dVar, @NotNull T t10);

    public d() {
    }
}
