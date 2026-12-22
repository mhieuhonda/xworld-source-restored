package pro.xworld.app.views;

import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.views.d0;

/* JADX INFO: loaded from: classes8.dex */
public class p0 implements d0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function1 f42319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42320b;

    public final void count(int i10) {
        this.f42320b = i10;
    }

    @Override // pro.xworld.app.views.d0.c
    @NotNull
    public Fragment createFragment(int i10) {
        Function1 function1 = this.f42319a;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createFragment");
            function1 = null;
        }
        return (Fragment) function1.invoke(Integer.valueOf(i10));
    }

    @Override // pro.xworld.app.views.d0.c
    public int getCount() {
        return this.f42320b;
    }

    public final void createFragment(@NotNull Function1<? super Integer, ? extends Fragment> createFragment) {
        Intrinsics.checkNotNullParameter(createFragment, "createFragment");
        this.f42319a = createFragment;
    }
}
