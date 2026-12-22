package androidx.activity;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    public static final class a extends g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f561a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, Function1 function1) {
            super(z10);
            this.f561a = function1;
        }

        @Override // androidx.activity.g0
        public void handleOnBackPressed() {
            this.f561a.invoke(this);
        }
    }

    @NotNull
    public static final g0 addCallback(@NotNull OnBackPressedDispatcher onBackPressedDispatcher, androidx.lifecycle.a0 a0Var, boolean z10, @NotNull Function1<? super g0, Unit> onBackPressed) {
        Intrinsics.checkNotNullParameter(onBackPressedDispatcher, "<this>");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        a aVar = new a(z10, onBackPressed);
        if (a0Var != null) {
            onBackPressedDispatcher.addCallback(a0Var, aVar);
            return aVar;
        }
        onBackPressedDispatcher.addCallback(aVar);
        return aVar;
    }

    public static /* synthetic */ g0 addCallback$default(OnBackPressedDispatcher onBackPressedDispatcher, androidx.lifecycle.a0 a0Var, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            a0Var = null;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return addCallback(onBackPressedDispatcher, a0Var, z10, function1);
    }
}
