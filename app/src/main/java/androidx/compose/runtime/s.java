package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w3 f8172a;

    public /* synthetic */ s(Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0);
    }

    public static /* synthetic */ void getCurrent$annotations() {
    }

    public final Object getCurrent(k kVar, int i10) {
        return kVar.consume(this);
    }

    @NotNull
    public w3 getDefaultValueHolder$runtime_release() {
        return this.f8172a;
    }

    @NotNull
    public abstract w3 updatedStateOf$runtime_release(@NotNull f2 f2Var, w3 w3Var);

    public s(Function0 function0) {
        this.f8172a = new b1(function0);
    }
}
