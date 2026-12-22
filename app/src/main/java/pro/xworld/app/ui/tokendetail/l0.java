package pro.xworld.app.ui.tokendetail;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l0 implements androidx.lifecycle.l0, FunctionAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f40951a;

    public l0(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f40951a = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof androidx.lifecycle.l0) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    @NotNull
    public final kotlin.f getFunctionDelegate() {
        return this.f40951a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.l0
    public final /* synthetic */ void onChanged(Object obj) {
        this.f40951a.invoke(obj);
    }
}
