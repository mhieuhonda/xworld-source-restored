package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.c0;
import kotlin.reflect.jvm.internal.impl.types.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class b extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f31920b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull List<? extends g> value, @NotNull Function1<? super c0, ? extends d0> computeType) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(computeType, "computeType");
        this.f31920b = computeType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public d0 getType(@NotNull c0 module) {
        Intrinsics.checkNotNullParameter(module, "module");
        d0 d0Var = (d0) this.f31920b.invoke(module);
        if (!kotlin.reflect.jvm.internal.impl.builtins.f.isArray(d0Var) && !kotlin.reflect.jvm.internal.impl.builtins.f.isPrimitiveArray(d0Var)) {
            kotlin.reflect.jvm.internal.impl.builtins.f.isUnsignedArrayType(d0Var);
        }
        return d0Var;
    }
}
