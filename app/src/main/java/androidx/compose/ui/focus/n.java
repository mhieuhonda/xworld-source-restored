package androidx.compose.ui.focus;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    public static final class a implements r, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f8539a;

        public a(Function1 function1) {
            this.f8539a = function1;
        }

        @Override // androidx.compose.ui.focus.r
        public final /* synthetic */ void apply(m mVar) {
            this.f8539a.invoke(mVar);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof r) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final kotlin.f getFunctionDelegate() {
            return this.f8539a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    @NotNull
    public static final androidx.compose.ui.m focusProperties(@NotNull androidx.compose.ui.m mVar, @NotNull Function1<? super m, Unit> function1) {
        return mVar.then(new FocusPropertiesElement(new a(function1)));
    }
}
