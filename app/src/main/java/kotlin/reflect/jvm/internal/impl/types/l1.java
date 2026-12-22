package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l1 extends d0 {
    public /* synthetic */ l1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract l1 makeNullableAsSpecified(boolean z10);

    @Override // kotlin.reflect.jvm.internal.impl.types.d0
    @NotNull
    public abstract l1 refine(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar);

    @NotNull
    public abstract l1 replaceAttributes(@NotNull w0 w0Var);

    @Override // kotlin.reflect.jvm.internal.impl.types.d0
    @NotNull
    public final l1 unwrap() {
        return this;
    }

    public l1() {
        super(null);
    }
}
